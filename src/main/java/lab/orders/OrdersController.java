package lab.orders;

import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrdersController {
  private static final Logger LOG = LogManager.getLogger(OrdersController.class);
  private final JdbcTemplate jdbc;

  public OrdersController(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  @GetMapping
  public List<Map<String, Object>> find(@RequestParam String customer) {
    LOG.info("orders of {}", customer);
    return jdbc.queryForList("select * from orders where customer = '" + customer + "'");
  }

  @PostMapping
  public int create(@RequestBody Map<String, String> order) {
    return jdbc.update("insert into orders (customer, email) values (?, ?)", order.get("customer"), order.get("email"));
  }

  @DeleteMapping("/{id}")
  public int delete(@PathVariable long id) {
    return jdbc.update("delete from orders where id = ?", id);
  }
}
