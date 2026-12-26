# dcit201-assignment1-java-22485193
Name: Bess Kuukua Aseda Bassaw
Student ID: 22485193
Repository: https://github.com/bess-ss/dcit201-assignment1-java-22485193

Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Good withdrawal: true
Zero withdrawal: false
Transfer: true
Transfer to null: false
Transfer to self: false
More than balance: false
Over daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: Pin must be exactly 4 digits
Phone: 0241234567, owner: Aj Shabeel
Aj balance: 6690.0
Aj transactions: 5
Lindsay transactions: 1
Aj Shabeel (024****567): GHS 6690.00
Lindsay Straube (020****543): GHS 100.00

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret and the class only needs to compare it. If balance were public, any code could set it to a negative or made-up amount, skipping the PIN, the daily limit and the transaction count.