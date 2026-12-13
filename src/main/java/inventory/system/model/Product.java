package inventory.system.model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class Product
{
    private       Integer id;
    private       String name;
    private       BigDecimal price;
    private final Category category;
    private       Integer quantity;


    public Product(Integer id, String name, BigDecimal price, Category category, Integer quantity)
    {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public Product(String name, BigDecimal price, Category category, Integer quantity)
    {
        this.name = name;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public Integer getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public Category getCategory()
    {
        return category;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id) && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, name);
    }

    @Override
    public String toString()
    {
        Locale ptBr = Locale.of("pt", "BR");
        String formattedPrice = NumberFormat.getCurrencyInstance(ptBr).format(price);

        return "%s - %s - %d unit(s) - %s".formatted(name, formattedPrice, quantity, category.getName());
    }
}
