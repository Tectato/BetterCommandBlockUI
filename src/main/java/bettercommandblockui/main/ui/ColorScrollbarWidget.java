package bettercommandblockui.main.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.rendertype.RenderType;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import org.joml.AxisAngle4d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class ColorScrollbarWidget extends ScrollbarWidget{
    boolean locked = false;
    int color;
    public ColorScrollbarWidget(int x, int y, int width, int height, Component message, ColorPicker.COLOR color) {
        super(x, y, width, height, message, true);
        int colorInt = switch (color) {
            case RED -> 0xFF0000;
            case GREEN -> 0x00FF00;
            case BLUE -> 0x0000FF;
            case ALPHA -> 0xFFFFFF;
        };
        this.color = 0xFF000000 | colorInt;
        setScale(width*2);
        this.barLength = 1;
    }

    public void setLocked(boolean value){
        locked = value;
    }

    @Override
    protected void renderFrame(GuiGraphicsExtractor graphics){
        graphics.pose().pushMatrix();
        graphics.pose().translate(getX() + getWidth()/2.0f, getY() + getHeight()/2.0f);
        graphics.pose().rotate((float) (0.5f * Math.PI));
        graphics.fillGradient(-getHeight()/2, -getWidth()/2, getHeight()/2, getWidth()/2, locked ? (color & 0xFF7F7F7F) : color, 0xFF000000);
        graphics.pose().popMatrix();
    }

    @Override
    protected void renderSlider(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        boolean highlighted = (this.checkHovered(mouseX, mouseY) || this.dragging);
        int posX = this.getX() + (int)(pos * (length - barLength));
        int posY = this.getY();
        graphics.fill(posX, posY, posX + 1, posY + 9, highlighted ? 0xFFFFFFFF : 0xFFA0A0A0);
        graphics.fill(posX + 1, posY + 1, posX + 2, posY + 10, 0xFF000000);
    }

    @Override
    protected boolean checkHovered(double mouseX, double mouseY){
        if (!visible) return false;
        return mouseX >= this.getX() && mouseY >= this.getY() && mouseX < this.getX() + width && mouseY < this.getY() + this.height;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
        if (this.isValidClickButton(click.buttonInfo()) && this.checkHovered(click.x(), click.y())) {
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            this.onClick(click, doubled);
            return true;
        }
        return false;
    }

    @Override
    public void onClick(MouseButtonEvent click, boolean doubled) {
        if (!this.visible) {
            return;
        }
        pos = Math.min(Math.max((click.x() - getX())/width, 0), 1);
        if ((changedListener != null)){
            changedListener.accept(pos);
        }
        dragging = true;
        prevMouseX = click.x();
        prevMouseY = click.y();
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent click, double dx, double dy){
        onDrag(click, dx, dy);
        return true;
    }

    @Override
    public void onDrag(MouseButtonEvent click, double distX, double distY){
        if(dragging) {
            double posBefore = pos;
            pos = Math.min(Math.max(pos + distX/(length-barLength), 0), 1);
            if ((changedListener != null) && (Math.abs(posBefore-pos) > 0.0d)){
                changedListener.accept(pos);
            }
        }
    }
}
