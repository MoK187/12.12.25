package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SimpleList myList = new SimpleList();

        // Werte anhängen
        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        // insertAfter testen
        myList.insertAfter(45, 4);

        // delete testen
        myList.delete(45);

        // kleine Checks 
        System.out.println(myList.getFirst().value); // sollte 12 sein
        System.out.println(myList.getLast().value);  // sollte 60 sein
    

	}

}
