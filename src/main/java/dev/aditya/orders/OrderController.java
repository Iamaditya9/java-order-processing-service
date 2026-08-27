package dev.aditya.orders;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.concurrent.CopyOnWriteArrayList; import java.util.concurrent.atomic.AtomicLong;
@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final AtomicLong ids=new AtomicLong(); private final List<Order> orders=new CopyOnWriteArrayList<>();
 @GetMapping public List<Order> list(@RequestParam(required=false) String status){if(status==null||status.isBlank())return orders;return orders.stream().filter(x->x.status().equalsIgnoreCase(status)).toList();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Order create(@RequestBody NewOrderRequest r){Order o=new Order(ids.incrementAndGet(),r.customer(),r.product(),r.quantity(),"RECEIVED");orders.add(o);return o;}
 @PatchMapping("/{id}/status") public Order updateStatus(@PathVariable long id,@RequestParam String value){Order old=orders.stream().filter(x->x.id()==id).findFirst().orElseThrow(()->new IllegalArgumentException("order not found"));Order n=new Order(old.id(),old.customer(),old.product(),old.quantity(),value.toUpperCase());orders.set(orders.indexOf(old),n);return n;}
 public record NewOrderRequest(String customer,String product,int quantity){}
}