package AST;

public class ElseStatement extends TreeNode{

        private Block block; // The block to execute if the condition is false

        public ElseStatement(Block block) {
            this.block = block;
        }

        public Block getBlock() {
            return block;
        }

        @Override
        public String toString() {
            return "\nElseStatement{" +
                   block +
                    "\n}";
        }
    @Override
    public String generateCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("else ");
        if (block != null) {
            sb.append(block.generateCode());
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
    }
