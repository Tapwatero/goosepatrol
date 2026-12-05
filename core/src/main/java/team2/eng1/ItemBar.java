package team2.eng1;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class ItemBar {
    PlayerActorState playerState = PlayerActorState.getInstance();
    List<Item> hotbar = new ArrayList<>();
    int currentItem = 0; // slot 1 equipped by default
    SpriteBatch spriteBatch = GameState.getInstance().batch;
    BitmapFont itemFont = new BitmapFont();

    public void render(float x, float y) {
        if (hotbar.size() == 0) {
            hotbar.add(new Item.Peashooter());
            hotbar.add(new Item.PineappleGrenade(3));
        }

        Sprite sprite = new Sprite();
        Texture itemBarTexture = new Texture("GooseItemBar.png");
        TextureRegion itemBarRegion = new TextureRegion(itemBarTexture);
        itemBarRegion.setRegion(1, 16, 64, 48);
        sprite.setRegion(itemBarRegion);
        sprite.setScale(20f);

        spriteBatch.draw(sprite, x - 30, y - 90, 60f, 60f);

        if (Gdx.input.isKeyJustPressed(Input.Keys.O) && (hotbar.size() < 5 || hotbar.contains(null))) {
            if (hotbar.contains(null)) {
                hotbar.set(hotbar.indexOf(null), new Item.PineappleGrenade(1));
            } else {
                hotbar.add(new Item.PineappleGrenade(1));
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
            if (currentItem >= 0 && currentItem < hotbar.size()) {
                hotbar.set(currentItem, null);
                currentItem = -1;
            }
        }

        for (int slot = 0; slot < hotbar.size(); slot++) {
            Item item = hotbar.get(slot);
            if (item != null) {
                spriteBatch.draw(item.getTexture(), x - 27 + (slot * 11), y - 42, 8, 9);
                itemFont.getData().setScale(0.5f);
                itemFont.draw(spriteBatch, String.format("%d", item.getItemCount()), x - 23 + (slot * 11), y - 38);
            }
        }

        boolean spacePressed = Gdx.input.isKeyJustPressed(Input.Keys.SPACE);
        boolean zeroPressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_0);
        boolean onePressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_1);
        boolean twoPressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_2);
        boolean threePressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_3);
        boolean fourPressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_4);
        boolean fivePressed = Gdx.input.isKeyJustPressed(Input.Keys.NUM_5);

        boolean peashooterSelected = currentItem >= 0
                && currentItem < hotbar.size()
                && hotbar.get(currentItem) instanceof Item.Peashooter;
        Peashooter.getInstance().setEquipped(peashooterSelected);

        if (spacePressed && currentItem >= 0 && currentItem < hotbar.size() && hotbar.get(currentItem) != null) {
            hotbar.get(currentItem).use();
        }
        if (zeroPressed) {
            currentItem = -1; // no item equipped
        }
        if (onePressed) {
            currentItem = 0;
        }
        if (twoPressed) {
            currentItem = 1;
        }
        if (threePressed) {
            currentItem = 2;
        }
        if (fourPressed) {
            currentItem = 3;
        }
        if (fivePressed) {
            currentItem = 4;
        }
    }

    public int getCurrentItemSlot() {
        return currentItem;
    }

    public void addItemToBar(Item itemID, int itemBarSlot) {
        hotbar.set(itemBarSlot, itemID);
    }

    public void highlightSlot(ShapeRenderer slotRenderer) {
        if (currentItem >= 0) {
            slotRenderer.begin(ShapeRenderer.ShapeType.Line);
            slotRenderer.setColor(Color.LIGHT_GRAY);
            slotRenderer.rect(200 + (currentItem * 45), 15, 45, 60);
            slotRenderer.end();
        }
    }

    public void drawItems(SpriteBatch spriteBatch) {
        for (Item item : hotbar) {
            return;
        }
    }
}