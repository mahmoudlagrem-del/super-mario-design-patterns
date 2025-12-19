package model.enemy;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EnemyGroup extends Enemy {
    private List<Enemy> enemies = new ArrayList<>();

    public EnemyGroup(double x, double y, BufferedImage style) {
        super(x, y, style);
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public void removeEnemy(Enemy enemy) {
        enemies.remove(enemy);
    }

    @Override
    public void updateLocation() {
        // Itération avec Iterator pour gérer suppression en toute sécurité
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy enemy = it.next();
            enemy.updateLocation();
            
        }
    }

    @Override
    public void draw(Graphics g) {
        // Itération sur une copie pour éviter ConcurrentModificationException
        for (Enemy enemy : new ArrayList<>(enemies)) {
            enemy.draw(g);
        }
    }
}