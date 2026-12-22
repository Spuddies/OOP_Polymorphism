## Lab 8

## 1. What is the difference between the reference type and the object type in Product p = new Book(...)?
Product is the reference type, and Book is the object type. In Product p = new Book(), Product tells the compiler which methods you can call through p. new Book() creates the actual object. This works because Book extends Product, so every Book is a Product.
## 2. Why does p.getAuthor() fail to compile when p refers to a Book?
p.getAuthor() fails because Product has no getAuthor() method. The compiler checks the declared type of p, which is Product. If you declare the variable as Book p = new Book(), then p.getAuthor() compiles because Book defines that method.
## 3. Why does product.calculatePrice() return different results for different products in the same loop?
product.calculatePrice() uses the actual object’s version of the method. This is called runtime polymorphism. In your loop, the €45 book uses Book.calculatePrice() and returns €40.50 after a 10% discount. The €100 headphones use Electronics.calculatePrice() and return €95.00 after a 5% discount. The €10 notebook uses Product.calculatePrice() and returns €10.00.
## 4. What is the purpose of @Override and how does it help detect mistakes?
@Override asks the compiler to check that a method overrides an inherited method. For example, if you accidentally wrote calculateprice() with a lowercase p, @Override would flag the mistake. Without the annotation, Java would accept it as a separate method, and the loop would still call the inherited calculatePrice().
## 5. Why did ProductService not need to change when Electronics was introduced?
ProductService already works with any Product subclass. Its addProduct(Product) method can accept an Electronics object, and its ArrayList<Product> can store it. The existing loop calls product.calculatePrice(), so putting the 5% discount in Electronics.calculatePrice() was enough.


## Lab 9

## 1. What is the difference between extends and implements?
Extends is used when a class inherits fields and methods from another class.
Implements is used when a class agrees to provide the methods defined by an interface.
A class can extend only one class but can implement multiple interfaces.

## 2. Why is Invoice not a subclass of Product? Why can both Book and Invoice implement Printable?
An Invoice is not a type of Product. It is a record of a transaction. Both Book and Invoice can implement Printable because they can provide their own implementation of getDisplayText(), even though they are unrelated classes.

## 3. Why does Java reject first.calculatePrice() when first is declared as Printable?
Java checks the reference type at compile time. The Printable interface only declares getDisplayText() and does not declare calculatePrice(). Therefore, Java rejects the method call even if the actual object is a Book.

## 4. How does the loop in DisplayService select the correct method for each object?
Java uses runtime polymorphism to select the correct implementation of getDisplayText() based on the actual object type at runtime.

## 5. What error did you observe when you removed the interface method from Invoice, and why?
Invoice is not abstract and does not override abstract
method getDisplayText() in Printable
This occurs because Invoice implements Printable and must provide an implementation of its abstract method, getDisplayText().

## 6. Why could you add Customer without modifying DisplayService?
DisplayService works with the Printable interface instead of specific classes. Since Customer implements Printable and provides its own getDisplayText() method, it can be added to the existing ArrayList<Printable> without changing the service.
