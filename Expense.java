public class Expense {

    private String id;
    private String description;
    private double amount;
    private String category;
    private String date;

    public Expense(String id, String description, double amount, String category, String date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getId() { 
        return id; 
    }
    public void setId(String id) { 
        this.id = id; 
    }

    public String getDescription() { 
        return description; 
    }
    public void setDescription(String description) { 
        this.description = description; 
    }

    public double getAmount() { 
        return amount; 
    }
    public void setAmount(double amount) { 
        this.amount = amount; 
    }

    public String getCategory() { 
        return category; 
    }
    public void setCategory(String category) { 
        this.category = category; 
    }

    public String getDate() { 
        return date; 
    }
    public void setDate(String date) { 
        this.date = date; 
    }

    @Override
    public String toString() {
        return String.format("ID: %-8s | Date: %-10s | Category: %-15s | Amount: $%7.2f | Desc: %s",
                id, date, category, amount, description);
    }
}
