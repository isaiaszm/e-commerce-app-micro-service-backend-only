package com.isazm.ecommerce.order;

import com.isazm.ecommerce.customer.CustomerClient;
import com.isazm.ecommerce.exception.BusinessException;
import com.isazm.ecommerce.kafka.OrderConfirmation;
import com.isazm.ecommerce.kafka.OrderProducer;
import com.isazm.ecommerce.orderline.OrderLineRequest;
import com.isazm.ecommerce.orderline.OrderLineService;
import com.isazm.ecommerce.payment.PaymentClient;
import com.isazm.ecommerce.payment.PaymentRequest;
import com.isazm.ecommerce.product.ProductClient;
import com.isazm.ecommerce.product.PurchaseRequest;
import com.isazm.ecommerce.product.PurchaseResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;


    public Integer createOrder(@Valid OrderRequest request) {
        //check the customer --> OpenFeign

        var customer =  this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(()-> new BusinessException("Cannot create order:: No customer exists with the provided ID:: "+request.customerId()));

        //purchase the product --> product-microservice
        var purchasedProducts = this.productClient.purchaseProducts(request.products());

        //persist order
        var order = repository.save(mapper.toOrder(request));

        for(PurchaseRequest purchaseRequest : request.products()){

        //persist order line
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                    null,
                    order.getId(),
                    purchaseRequest.productId(),
                    purchaseRequest.quantity())
            );

        }





        //start payment process
        var paymentRequest = new PaymentRequest(
                request.amount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer
        );

        paymentClient.requestOrderPayment(paymentRequest);


        //send the order confirmation --> notification-microservice(kafka)
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.amount(),
                        request.paymentMethod(),
                        customer,
                        purchasedProducts
                )
        );


        return order.getId();
    }

    public List<OrderResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(mapper::fromOrder)
                .toList();
    }

    public OrderResponse findById(Integer orderId) {

        return repository.findById(orderId)
                .map(mapper::fromOrder)
                .orElseThrow(()-> new EntityNotFoundException(String.format("Order not found with ID:: %d", orderId)));
    }
}
