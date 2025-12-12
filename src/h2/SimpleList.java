package h2; 


public class SimpleList {


    Node head; 
    // head = Dummy-Kopf der Liste
    // speichert KEINEN echten Wert und zeigt auf den ersten echten Knoten (oder null, wenn Liste leer)


    public SimpleList() {
        head = new Node(Integer.MIN_VALUE);
        // Dummy-Head wird immerwieder erzeugt
        // Vorteiles gibt kein Sonderfall bei append / delete / insert
    }

    public void append(int value) {
        // Fügt einen neuen Knoten ans ende der Liste an

        Node current = head;
        // Start immer beim head         dummy 

        while (current.next != null) {
            // Laufe so lange weiter, bis der letzte Knoten erreicht ist
            current = current.next;
        }

        current.next = new Node(value);
        // Neuer Knoten wird hinten angehängt
    }

    public Node getFirst() {
        // Gibt den ersten echten Knoten zurück

        if (head.next == null) {
            // Liste  wird leer
            return null;
        }
        return head.next;
        // Erster echter Knoten steht immer bei head.next
    }

    public Node getLast() {
        // Gibt den letzten echten Knoten zurück

        if (head.next == null) {
            // Liste leer
            return null;
        }

        Node current = head.next;
        // Start beim ersten echten Knoten

        while (current.next != null) {
            // Laufe bis zum letzten Knoten
            current = current.next;
        }

        return current;
        // current ist jetzt der letzte Knoten
    }

    public Node findFirst(int value) {
        // Sucht das erste Vorkommen eines Wertes

        Node current = head.next;
        // Suche startet beim ersten echten Knoten

        while (current != null) {
            // Solange noch Knoten existieren
            if (current.value == value) {
                // Treffer gefunden
                return current;
            }
            current = current.next;
            // Weiter zum nächsten Knoten
        }

        return null;
        // Wert nicht gefunden
    }

    public boolean insertAfter(int preValue, int newValue) {
        // Fügt newValue direkt nach  preValue ein

        Node suchen = findFirst(preValue);
        // Zuerst Knoten mit preValue suchen

        if (suchen == null) {
            // preValue existiert nicht
            return false;
        }

        Node newNode = new Node(newValue);
        // Neuer Knoten wird erzeugt

        newNode.next = suchen.next;
        // ERST alten Nachfolger sichern das ist sehr wichtig 

        suchen.next = newNode;
        // Dann neuen Knoten einhängen

        return true;
        // Einfügen erfolgreich
    }

    public boolean delete(int value) {
        // Löscht das erste Vorkommen von value

        Node prev = head;
        // prev = Vorgänger startet beim Dummy Head

        Node current = head.next;
        // current = aktueller Knoten

        while (current != null) {
            // Solange es noch Knoten gibt
            if (current.value == value) {
                // Treffer gefunden
                prev.next = current.next;
                // Knoten wird übersprungen = gelöscht
                return true;
            }
            prev = current;
            // Vorgänger weiterschieben
            current = current.next;
            // Aktuellen Knoten weiterschieben
        }

        return false;
        // Wert nicht gefunden
    }
}
