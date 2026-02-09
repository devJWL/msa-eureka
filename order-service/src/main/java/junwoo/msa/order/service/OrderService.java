package junwoo.msa.order.service;

import junwoo.msa.order.infrastructure.ProductClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductClient productClient;

    public String getOrder(String orderId) {
        if (orderId.equals("1")) {
            String productId = "2";
            String productInfo = getProductInfo(productId);
            return "Your order is " + orderId + " and " + productInfo;
        }
        return "Not exist order ...";
    }

    private String getProductInfo(String productId) {
        return productClient.getProduct(productId);
    }
}
