package src.task_2;

import src.add.Point;
import src.add.Point3D;
import src.add.Line;

public class GenericLine<T extends Point> extends Line {

    private final Class<T> pointType;

    public GenericLine(T start, T end, Class<T> pointType) {
        super(start, end);
        if (pointType == null) {
            throw new IllegalArgumentException("Тип точки обязателен");
        }
        this.pointType = pointType;
    }

    
    private T cast(Point p) {
        if (p == null) throw new IllegalArgumentException("Точка не может быть null");
        if (!pointType.isInstance(p)) {
            throw new IllegalArgumentException(
                "Ожидался тип " + pointType.getSimpleName() +
                ", получен " + p.getClass().getSimpleName());
        }
        return pointType.cast(p);
    }

    @Override
    public T getStart() { return cast(super.getStart()); }

    @Override
    public T getEnd()   { return cast(super.getEnd()); }

    @Override
    public void setStart(Point start) { super.setStart(cast(start)); }

    @Override
    public void setEnd(Point end)     { super.setEnd(cast(end)); }

    @Override
    public String toString() {
        return "Обобщённая линия от {" + getStart() + "} до {" + getEnd() + "}";
    }







    // 2.1 зд
    public <T extends Point> GenericLine<T> shiftStartX(GenericLine<T> line) {
        if (line == null) {
            throw new IllegalArgumentException("Линия не может быть null");
        }
        T oldStart = line.getStart();
        double newX = oldStart.getX() + 10;

        // Создаём новую точку того же типа, что и старая
        T newStart = createShifted(oldStart, newX);
        line.setStart(newStart);
        return line;
    }

    // Вспомогательный метод: создаём точку того же типа со сдвинутым х
    @SuppressWarnings("unchecked")
    private <T extends Point> T createShifted(T oldPoint, double newX) {
        if (oldPoint instanceof Point3D) {
            Point3D p3 = (Point3D) oldPoint;
            return (T) new Point3D(newX, p3.getY(), p3.getZ());
        } else {
            return (T) new Point(newX, oldPoint.getY());
        }
    }
}