package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Lista Simplemente Ordenada");

        OrderedSinglyList<Integer> list = new OrderedSinglyList<>();

        list.add(5);
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(4);

        System.out.println("Lista ordenada: " + list);

        System.out.println("Contiene 3? " + list.contains(3));
        list.remove(3);
        System.out.println("Después de remover 3: " + list);
        System.out.println("Contiene 3? " + list.contains(3));

        System.out.println("Iterando:");
        for (Integer v : list) {
            System.out.println("  -> " + v);
        }

        System.out.println("Tamaño: " + list.size() + ", vacía: " + list.isEmpty());
    }
}