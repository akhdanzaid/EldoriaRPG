package game;

import character.Player;
import character.Enemy;
import item.Weapon;
import item.Armor;
import java.util.*;

public class Game {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static int storyStage = 1;

    public static void main(String[] args) {
        showIntro();

        System.out.print("Masukkan nama pahlawanmu: ");
        String name = scanner.nextLine();
        Player player = new Player(name);

        showPrologue(player);

        while (true) {
            System.out.println("\n1. Status  2. Bertarung  3. Gunakan Potion  4. Toko  5. Lanjut Cerita  6. Keluar");
            System.out.print("Pilih: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> player.showStatus();
                case "2" -> battle(player);
                case "3" -> {
                    player.usePotion();
                    System.out.println("\n== Status Hp ==");
                    System.out.println("Kamu    : " + player.getHpBar());
                }
                case "4" -> openShop(player);
                case "5" -> nextStory(player);
                case "6" -> {
                    System.out.println("Sampai jumpa, " + player.getName() + "!");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    public static void showIntro() {
        System.out.println("=== TEXT RPG - Eldoria RPG: Goblin Siege ===");
        System.out.println("Dalam dunia Eldoria yang dulu damai, kini para monster mulai menyerang desa-desa.");
        System.out.println("Sebagai pahlawan terpilih, kamu memiliki takdir untuk menyelamatkan dunia ini...");
        System.out.println();
    }

    public static void showPrologue(Player player) {
        System.out.println("\n>> Pahlawan " + player.getName() + ", kamu tiba di desa yang terbakar oleh serangan goblin.");
        System.out.println(">> Seorang warga tua berkata: \"Tolong... selamatkan desa ini...\"");
        System.out.println(">> Kamu mengepalkan tangan dan bersiap bertempur demi Eldoria!");
    }

    // story (5)
    public static void nextStory(Player player) {
        switch (storyStage) {
            case 1 -> {
                System.out.println("\n>> Kamu mencoba ingin mengalahkan goblin, kemudian seorang pengelana bernama Elric datang untuk membantumu.");
                System.out.println(">> Elric: \"Kau butuh senjata yang lebih baik. Di utara ada reruntuhan kuno...\"");
                storyStage++;
            }
            case 2 -> {
                System.out.println("\n>> Kamu akhirnya tiba di reruntuhan kuno dan menemukan sebuah pedang tua.");
                Weapon foundWeapon = new Weapon("Pedang Perunggu", 5);
                Weapon currentWeapon = player.getWeapon();

                if (currentWeapon == null) {
                    System.out.println(">> Kamu mengambil " + foundWeapon.getName() + " (+" + foundWeapon.getBonus() + " Attack)!");
                    player.equipWeapon(foundWeapon);
                } else if (currentWeapon.getBonus() >= foundWeapon.getBonus()) {
                    System.out.println(">> Tapi kamu merasa " + foundWeapon.getName() + " tidak lebih baik dari senjatamu sekarang (" 
                                        + currentWeapon.getName() + " +" + currentWeapon.getBonus() + ").");
                } else {
                    System.out.println(">> Senjata baru ini terasa lebih kuat! Kamu mengganti " + currentWeapon.getName() + " dengan " 
                                        + foundWeapon.getName() + ".");
                    player.equipWeapon(foundWeapon);
                }
                storyStage++;
            }
            case 3 -> {
                if (player.getLevel() < 2) {
                    System.out.println("\n>> Suara menyeramkan terdengar... Tapi kamu belum cukup kuat untuk menghadapinya.");
                    System.out.println(">> Kamu harus mencapai Level 2 untuk menghadapi monster itu!");

                    while (true) {
                        System.out.println("\n1. Serang  2. Potion  3. Lari");
                        System.out.print("Aksi: ");
                        String input = scanner.nextLine();
                        System.out.println("\n== Status Pertarungan ==");

                        switch (input) {
                            case "1" -> {
                                System.out.println(">> Kamu terlalu nekad dan diserang secara tiba-tiba oleh kekuatan gelap...");
                                System.out.println(">> Kamu gugur!");
                                System.out.println("\n==========");
                                System.out.println("GAME OVER!");
                                System.out.println("==========");
                                System.exit(0);
                            }
                            case "2" -> {
                                player.usePotion();
                                System.out.println("\n== Status Hp ==");
                                System.out.println("Kamu    : " + player.getHpBar());
                            }
                            case "3" -> {
                                System.out.println("Kamu kabur dari pertempuran!");
                                return;
                            }
                            default -> System.out.println("Aksi tidak dikenali!");
                        }
                    }
                } else {
                    System.out.println("\n>> Tiba-tiba, monster muncul dari balik reruntuhan!");
                    Enemy kingGoblin = new Enemy("King Goblin", 90, 18);
                    startStoryBattle(player, kingGoblin);
                    storyStage++; // Lanjutkan cerita setelah pertempuran
                }
            }
            case 4 -> {
                System.out.println("\n>> Setelah pertempuran sengit, kamu menemukan peti berisi armor pelindung.");
                System.out.println(">> Kamu mendapatkan Armor Kulit (+3 Defense)!");
                player.equipArmor(new Armor("Armor Kulit", 3));
                storyStage++;
            }
            default -> {
                        System.out.println("\n>> Akhirnya Dunia Eldoria menjadi sedikit lebih tenang");
                        System.out.println(">> Warga bisa melanjutkan aktivitasnya kembali, namun berita tak mengenakan datang dari istana...");
                        System.out.println(">> Ternyata, monster yang kamu hadapi sebelumnya, dikendalikan oleh sesuatu yang lebih kuat dan lebih berbahaya...");
                        System.out.println(">> Sesuatu yang berhubungan dengan kekuatan gelap yang mengancam Dunia Eldoria");
                        System.out.println(">> Kamu harus siap untuk menghadapi tantangan baru yang akan datang");
                        System.out.println("\n==========");
                        System.out.println("BERSAMBUNG!");
                        System.out.println("==========");
                        System.exit(0);
            }

        }
    }

    // goblin battle (2)
    public static void battle(Player player) {
        Enemy enemy = new Enemy("Goblin", 60, 12);
        System.out.println("\n>> Musuh muncul: " + enemy.getName());

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n1. Serang  2. Potion  3. Lari");
            System.out.print("Aksi: ");
            String input = scanner.nextLine();
            System.out.println("\n== Status Pertarungan ==");

            switch (input) {
                case "1" -> {
                    player.attack(enemy);
                    if (enemy.isAlive()) enemy.attack(player);
                }
                case "2" -> {
                    player.usePotion();
                }
                case "3" -> {
                    System.out.println("Kamu kabur dari pertempuran!");
                    return;
                }
                default -> System.out.println("Aksi tidak dikenali!");
            }

            System.out.println("\n== Status Hp ==");
            System.out.println("Kamu    : " + player.getHpBar());       
            System.out.println(enemy.getName() + "  : " + enemy.getHpBar());
        }

        if (!player.isAlive()) {
            System.out.println(">> Kamu kalah...");
            System.out.println("\n==========");
            System.out.println("GAME OVER!");
            System.out.println("==========");
            System.exit(0);
        } else {
            System.out.println(">> Kamu menang!");
            player.gainXP(30);
            player.addGold(20);
        }
    }

    // boss battle (3)
    public static void startStoryBattle(Player player, Enemy enemy) {
        System.out.println(">> Musuh muncul: " + enemy.getName());

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n1. Serang  2. Potion");
            System.out.print("Aksi: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> {
                    player.attack(enemy);
                    if (enemy.isAlive()) enemy.attack(player);
                }
                case "2" -> player.usePotion();
                default -> System.out.println("Aksi tidak dikenali!");
            }

            System.out.println("\n== Status Hp ==");
            System.out.println("Kamu  : " + player.getHpBar());
            System.out.println(enemy.getName() + "  : " + enemy.getHpBar());
        }

        if (!player.isAlive()) {
            System.out.println(">> Kamu gugur dalam pertarungan... Dunia Eldoria terancam bahaya!");
            System.out.println("\n==========");
            System.out.println("GAME OVER!");
            System.out.println("==========");
            System.exit(0);
        } else {
            System.out.println(">> Kamu berhasil mengalahkan " + enemy.getName() + " dan merasa semakin kuat!");
            player.gainXP(50);
            player.addGold(40);
        }
    }

    // toko
    public static void openShop(Player player) {
        System.out.println("\n>> Selamat datang di toko!");
        System.out.println("1. Potion (10 gold)\n2. Pedang Besi (+8 Attack, 30 gold)\n3. Armor Besi (+5 Defense, 25 gold)\n4. Keluar");
        System.out.print("Pilihan: ");
        String input = scanner.nextLine();

        switch (input) {
            case "1" -> {
                if (player.spendGold(10)) {
                    player.addPotion();
                    System.out.println(">> Kamu membeli 1 potion.");
                } else {
                    System.out.println(">> Gold tidak cukup!");
                }
            }
            case "2" -> {
                if (player.spendGold(30)) {
                    player.equipWeapon(new Weapon("Pedang Besi", 8));
                    System.out.println(">> Kamu membeli dan memakai Pedang Besi.");
                } else {
                    System.out.println(">> Gold tidak cukup!");
                }
            }
            case "3" -> {
                if (player.spendGold(25)) {
                    player.equipArmor(new Armor("Armor Besi", 5));
                    System.out.println(">> Kamu membeli dan memakai Armor Besi.");
                } else {
                    System.out.println(">> Gold tidak cukup!");
                }
            }
            case "4" -> System.out.println(">> Keluar dari toko.");
            default -> System.out.println(">> Pilihan tidak tersedia!");
        }
    }
}
