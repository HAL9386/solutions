import java.util.*;
import java.util.stream.*;

class MovieRentingSystem {
    private record Copy(int shop, int movie, int price) {}

    private static final Comparator<Copy> BY_PRICE_SHOP =
        Comparator.comparingInt(Copy::price).thenComparingInt(Copy::shop);

    private static final Comparator<Copy> BY_PRICE_SHOP_MOVIE =
        Comparator.comparingInt(Copy::price).thenComparingInt(Copy::shop).thenComparingInt(Copy::movie);

    // 主键索引：(shop, movie) -> price，O(1) 点查
    private final Map<Long, Integer> primary = new HashMap<>();
    // 二级索引1：search 用，movie -> TreeSet<Copy> 按 (price, shop) 排序
    private final Map<Integer, TreeSet<Copy>> searchIndex = new HashMap<>();
    // 二级索引2：report 用，全局 TreeSet<Copy> 按 (price, shop, movie) 排序
    private final TreeSet<Copy> reportIndex = new TreeSet<>(BY_PRICE_SHOP_MOVIE);

    public MovieRentingSystem(int n, int[][] entries) {
        for (int[] e : entries) {
            int shop = e[0], movie = e[1], price = e[2];
            primary.put(key(shop, movie), price);
            searchIndex.computeIfAbsent(movie, k -> new TreeSet<>(BY_PRICE_SHOP))
                       .add(new Copy(shop, movie, price));
        }
    }

    public List<Integer> search(int movie) {
        var set = searchIndex.get(movie);
        if (set == null) return List.of();
        return set.stream().limit(5).map(Copy::shop).collect(Collectors.toList());
    }

    public void rent(int shop, int movie) {
        moveToRented(lookup(shop, movie));
    }

    public void drop(int shop, int movie) {
        moveToUnrented(lookup(shop, movie));
    }

    public List<List<Integer>> report() {
        return reportIndex.stream()
                .limit(5)
                .map(c -> List.of(c.shop(), c.movie()))
                .collect(Collectors.toList());
    }

    private Copy lookup(int shop, int movie) {
        return new Copy(shop, movie, primary.get(key(shop, movie)));
    }

    private void moveToRented(Copy copy) {
        searchIndex.get(copy.movie()).remove(copy);
        reportIndex.add(copy);
    }

    private void moveToUnrented(Copy copy) {
        reportIndex.remove(copy);
        searchIndex.get(copy.movie()).add(copy);
    }

    private long key(int shop, int movie) {
        return (long) shop << 32 | movie;
    }
}

/*
 * Your MovieRentingSystem object will be instantiated and called as such:
 * MovieRentingSystem obj = new MovieRentingSystem(n, entries);
 * List<Integer> param_1 = obj.search(movie);
 * obj.rent(shop,movie);
 * obj.drop(shop,movie);
 * List<List<Integer>> param_4 = obj.report();
 */
