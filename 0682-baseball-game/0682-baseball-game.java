class Solution {
    public int calPoints(String[] operations) {
        
        Stack<Integer> stack = new Stack<>();
        int n = operations.length;

        for(int i = 0; i < n; i++){

            if(operations[i].equals("C")) stack.pop();

            else if(operations[i].equals("D")) stack.push(stack.peek() * 2);

            else if(operations[i].equals("+")){
                int sum = stack.get(stack.size()-1) + stack.get(stack.size()-2);
                stack.push(sum);
            }

            else stack.push(Integer.parseInt(operations[i]));
        }

        int sum = 0;

        while(!stack.isEmpty()) sum += stack.pop();

        return sum;
    }
}