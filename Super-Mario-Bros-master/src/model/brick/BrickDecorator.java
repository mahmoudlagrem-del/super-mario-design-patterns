package model.brick;

public abstract class BrickDecorator extends Brick {

    protected Brick brick;

    public BrickDecorator(Brick brick) {
        super(brick.getX(), brick.getY(), brick.getStyle());
        this.brick = brick;
        setBreakable(brick.isBreakable());
        setEmpty(brick.isEmpty());
    }

    @Override
    public void setLocation(double x, double y) {
        super.setLocation(x, y);

        // ✅ protection indispensable
        if (brick != null) {
            brick.setLocation(x, y);
        }
    }
}