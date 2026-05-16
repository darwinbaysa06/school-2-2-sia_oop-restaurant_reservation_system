reservationsId=[]
reservationsName= []
reservationsDate= []
reservationsTime= []
reservationsAdults= []
reservationsChildren= []
reservationsSubtotal= []
reservationTicker = 1




def view_all_reservations():
    print("\n------------------------------------------------------------------------------------------------------------------------")
    print("#\tDate\t\tTime\t\tName\t\t\tAdults\tChildren")
    for i in range(len(reservationsId)):
        print(f"{reservationsId[i]}\t{reservationsDate[i]}\t{reservationsTime[i]}\t\t{reservationsName[i]}\t\t{reservationsAdults[i]}\t{reservationsChildren[i]}")
    print("-------------------------------------------------------------------------------------------------------------------------\n")


def make_reservation():
    global reservationTicker 
    try:
        
        name = input("Enter name: ")
        if not name:
            print("No data provided. Reservation not created.")
            return
        date = input("Enter date: ")
        if not date:
            print("No data provided. Reservation not created.")
            return
        time = input("Enter time: ")
        if not time:
            print("No data provided. Reservation not created.")
            return
        adults = int(input("Enter number of adults: "))
        children = int(input("Enter number of children: "))
    except ValueError:
        print("Value not allowed. Reservation not created.")
        return
    
    if adults + children == 0:
        print("Number of adults and children cannot be zero. Reservation not created.")
        return

    try:
        reservation_id = reservationTicker
        subtotal = (adults * 500) + (children * 300)

        reservationsId.append(reservation_id)
        reservationsName.append(name)
        reservationsDate.append(date)
        reservationsTime.append(time)
        reservationsAdults.append(adults)
        reservationsChildren.append(children)
        reservationsSubtotal.append(subtotal)

        reservationTicker += 1
    except Exception as error:
        print(f"Error: {error}")
        return
    print("Reservation created successfully.\n")
def delete_reservation():
    try:
        reservation_id = int(input("Enter reservation ID to delete: "))
    except ValueError: 
        print("Entered value not a number. Try again.") 
        return
    for i in range(len(reservationsId)):
        if reservationsId[i] == reservation_id:
            reservationsId.pop(i)
            reservationsName.pop(i)
            reservationsDate.pop(i)
            reservationsTime.pop(i)
            reservationsAdults.pop(i)
            reservationsChildren.pop(i)
            reservationsSubtotal.pop(i)
            print("Reservation deleted successfully.\n")
            return
    print("Reservation ID not found. Try again.\n")

def generate_report():
    printContent = "" 
    
    printContent +="\n------------------------------------------------------------------------------------------------------------------------\n"
    printContent+="\t\t\t\t\t\t\tREPORT\n"
    printContent+="#\tDate\t\t\tTime\t\tName\t\t\t\tAdults\tChildren\tSubtotal\n"
    for i in range(len(reservationsId)):
        printContent += f"{reservationsId[i]}\t{reservationsDate[i]}\t\t{reservationsTime[i]}\t\t{reservationsName[i]}\t\t\t{reservationsAdults[i]}\t{reservationsChildren[i]}\t\t{reservationsSubtotal[i]}\n"
        
    totalAdults = sum(reservationsAdults)
    totalChildren = sum(reservationsChildren)
    totalSubtotal = sum(reservationsSubtotal)
    
    printContent += f"Total Adults: {totalAdults}\n"
    printContent += f"Total Children: {totalChildren}\n"
    printContent += f"Grand Total: {totalSubtotal}\n"
    printContent +="\n....................................................nothing follows....................................................\n"
    printContent +=("-------------------------------------------------------------------------------------------------------------------------\n")

    timestamp = "Report generated on: " + __import__('datetime').datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    print(printContent)
    print("Saving report to report.txt...")
    try:
        with open("report.txt", "w") as file:
            file.write(timestamp + "\n" + printContent)
        print("Report saved successfully!\n")
    except OSError as error:
        print(f"Failed to save report: {error}\n")
    
while True:
        print("RESTAURANT RESERVATION SYSTEM\n")
        print("System Menu")
        print("a.   View All Reservations")
        print("b.   Make Reservation")
        print("c.   Delete Reservation")
        print("d.   Generate Report")
        print("e.   Exit")
        choice = input("Select:  ")

        if choice is None:
            break
    
        if choice == "a":
            view_all_reservations()
        elif choice == "b":
            make_reservation()
        elif choice == "c":
            delete_reservation()
        elif choice == "d":
            generate_report()
        elif choice == "e":
            print("Thank you!")
            break
        else:
            print("Invalid input! Try again")
    