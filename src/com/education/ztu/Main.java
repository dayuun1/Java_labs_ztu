package com.education.ztu;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Телефон", 15000.00, 10);
        Product p2 = new Product("Навушники", 1500.00, 50);
        Product p3 = new Product("Зарядка", 500.00, 100);
        Product p4 = new Product("Годинник", 8000.00, 20);
        Product p5 = new Product("Чохол", 200.00, 200);

        System.out.println("\n");
        List<Product> productsList = new ArrayList<>(Arrays.asList(p1, p2));
        productsList.add(p3);
        productsList.addAll(Arrays.asList(p4, p5));
        System.out.println("Початковий: " + productsList);
        productsList.set(0, new Product("Смартфон", 17000.00, 10));
        System.out.println("get(1): " + productsList.get(1));
        System.out.println("indexOf(p3): " + productsList.indexOf(p3));
        productsList.add(p3);
        System.out.println("lastIndexOf(p3): " + productsList.lastIndexOf(p3));
        productsList.remove(p3);
        productsList.sort(Comparator.comparing(Product::getName));
        System.out.println("Після sort: " + productsList);
        System.out.println("subList(0, 2): " + productsList.subList(0, 2));
        System.out.println("contains(p2): " + productsList.contains(p2));
        System.out.println("size: " + productsList.size());
        System.out.println("isEmpty: " + productsList.isEmpty());
        productsList.retainAll(Collections.singletonList(p2));
        System.out.println("Після retainAll(p2): " + productsList);
        productsList.toArray();
        productsList.clear();
        System.out.println("Після clear: " + productsList);

        System.out.println("\n");
        Deque<Product> productsDeque = new ArrayDeque<>();
        productsDeque.push(p1);
        productsDeque.offerLast(p2);
        productsDeque.offerLast(p3);
        System.out.println("Початковий: " + productsDeque);
        System.out.println("getFirst: " + productsDeque.getFirst());
        System.out.println("peekLast: " + productsDeque.peekLast());
        System.out.println("pop: " + productsDeque.pop());
        System.out.println("pollLast: " + productsDeque.pollLast());
        System.out.println("removeLast: " + productsDeque.removeLast());
        System.out.println("Залишилось: " + productsDeque);

        TreeSet<Product> productsSet = new TreeSet<>(Arrays.asList(p1, p2, p3, p4));
        productsSet.add(p5);
        System.out.println("Початковий: " + productsSet);
        System.out.println("first: " + productsSet.first());
        System.out.println("last: " + productsSet.last());
        System.out.println("headSet (price<1500): " + productsSet.headSet(p2));
        System.out.println("tailSet (price>=8000): " + productsSet.tailSet(p4));
        System.out.println("subSet (p3, p1): " + productsSet.subSet(p3, p1));
        Product temp = new Product("Тимч", 600.00, 1);
        System.out.println("ceiling (>=600): " + productsSet.ceiling(temp));
        System.out.println("floor (<=600): " + productsSet.floor(temp));
        System.out.println("higher (>p2): " + productsSet.higher(p2));
        System.out.println("lower (<p2): " + productsSet.lower(p2));
        productsSet.pollFirst();
        productsSet.pollLast();
        System.out.println("descendingSet: " + productsSet.descendingSet());

        System.out.println("\n");
        Map<String, Product> productMap = new HashMap<>();
        productMap.put(p1.getName(), p1);
        productMap.put(p2.getName(), p2);
        Map<String, Product> tempMap = new HashMap<>();
        tempMap.put(p3.getName(), p3);
        productMap.putAll(tempMap);
        productMap.putIfAbsent(p4.getName(), p4);
        System.out.println("Початковий: " + productMap);
        System.out.println("get(Телефон): " + productMap.get("Телефон"));
        System.out.println("containsKey(Годинник): " + productMap.containsKey("Годинник"));
        System.out.println("containsValue(p3): " + productMap.containsValue(p3));
        System.out.println("keySet: " + productMap.keySet());
        System.out.println("values: " + productMap.values());
        productMap.remove("Навушники");
        System.out.println("size: " + productMap.size());

        System.out.println("Робота з entrySet:");
        for (Map.Entry<String, Product> entry : productMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            if (entry.getKey().equals("Телефон")) {
                entry.setValue(new Product("Новий Телефон", 20000.00, 10));
            }
        }
        System.out.println("Після setValue: " + productMap);
        productMap.clear();

        System.out.println("\n");
        List<Product> productsCol = Arrays.asList(p1, p2, p3, p4, p5);
        List<Product> productsColCopy = new ArrayList<>(productsCol);

        System.out.println("Початковий: " + productsColCopy);

        Collections.sort(productsColCopy);
        System.out.println("sort: " + productsColCopy);

        int idx = Collections.binarySearch(productsColCopy, p3);
        System.out.println("binarySearch(p3): " + idx);

        Collections.reverse(productsColCopy);
        System.out.println("reverse: " + productsColCopy);

        Collections.shuffle(productsColCopy);
        System.out.println("shuffle: " + productsColCopy);

        System.out.println("max: " + Collections.max(productsColCopy));
        System.out.println("min: " + Collections.min(productsColCopy));

        List<Product> dest = Arrays.asList(p1, p1, p1, p1, p1);
        Collections.copy(dest, productsColCopy);
        System.out.println("copy (dest): " + dest);

        Collections.rotate(productsColCopy, 1);
        System.out.println("rotate(1): " + productsColCopy);

        Collections.fill(dest, p5);
        System.out.println("fill(p5): " + dest);

        productsColCopy.add(p3);
        System.out.println("frequency(p3): " + Collections.frequency(productsColCopy, p3));
        productsColCopy.remove(productsColCopy.size() - 1);

        Collections.checkedCollection(productsColCopy, Product.class);
    }
}