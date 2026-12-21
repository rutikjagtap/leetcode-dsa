class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>();
        for (String s : deadends) {
            dead.add(s);
        }
        if (dead.contains("0000")) {
            return -1;
        }
        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        q.offer("0000");
        visited.add("0000");
        int steps = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String curr = q.poll();
                if (curr.equals(target)) {
                    return steps;
                }
                char[] arr = curr.toCharArray();
                for (int j = 0; j < 4; j++) {
                    char original = arr[j];
                    arr[j] = (char) (original == '9' ? '0' : original + 1);
                    String next = new String(arr);

                    if (!dead.contains(next) && !visited.contains(next)) {
                        visited.add(next);
                        q.offer(next);
                    }
                    arr[j] = (char) (original == '0' ? '9' : original - 1);
                    next = new String(arr);
                    if (!dead.contains(next) && !visited.contains(next)) {
                        visited.add(next);
                        q.offer(next);
                    }
                    arr[j] = original;
                }
            }
            steps++;
        }

        return -1;
    }
}
