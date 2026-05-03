package model;

import java.util.ArrayList;
import java.util.List;

public class LogicGate {
    public enum GateType {
        AND, OR, NOT, XOR
    }
    
    private GateType type;
    private Position position;
    private List<Position> inputPositions;
    private List<Position> outputPositions;
    private boolean active;
    
    public LogicGate(GateType type, Position position) {
        this.type = type;
        this.position = position;
        this.inputPositions = new ArrayList<>();
        this.outputPositions = new ArrayList<>();
        this.active = false;
    }
    
    public GateType getType() {
        return type;
    }
    
    public Position getPosition() {
        return position;
    }
    
    public List<Position> getInputPositions() {
        return inputPositions;
    }
    
    public void addInputPosition(Position pos) {
        this.inputPositions.add(pos);
    }
    
    public List<Position> getOutputPositions() {
        return outputPositions;
    }
    
    public void addOutputPosition(Position pos) {
        this.outputPositions.add(pos);
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public boolean evaluate(boolean... inputs) {
        if (inputs.length == 0) {
            return false;
        }
        
        switch (type) {
            case AND:
                for (boolean input : inputs) {
                    if (!input) return false;
                }
                return true;
            case OR:
                for (boolean input : inputs) {
                    if (input) return true;
                }
                return false;
            case NOT:
                return !inputs[0];
            case XOR:
                boolean result = inputs[0];
                for (int i = 1; i < inputs.length; i++) {
                    result = result ^ inputs[i];
                }
                return result;
            default:
                return false;
        }
    }
    
    public String getName() {
        switch (type) {
            case AND:
                return "与门";
            case OR:
                return "或门";
            case NOT:
                return "非门";
            case XOR:
                return "异或门";
            default:
                return "未知门";
        }
    }
    
    public char getSymbol() {
        switch (type) {
            case AND:
                return '&';
            case OR:
                return '|';
            case NOT:
                return '!';
            case XOR:
                return '^';
            default:
                return '?';
        }
    }
}
