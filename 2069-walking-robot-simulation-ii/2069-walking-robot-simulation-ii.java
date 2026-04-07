class Robot {
    int W;
    int H;
    int x;
    int y;
    int dirX;
    int dirY;

    public Robot(int width, int height) {
        W = width;
        H = height;
        dirX = 1;
        dirY = 0;
        x = 0;
        y = 0;
    }
    
    private void rotate() {
        if (dirX != 0) {
            dirY = dirX;
            dirX = 0;
        } else {
            dirX = -dirY;
            dirY = 0;
        }
    }

    public void step(int num) {
        while (num > 0) {
            if (x == 0 && y == 0 && num / (2 * W + 2 * H - 4) > 0) {
                num = num % (2 * W + 2 * H - 4);
                if (num > 0) {
                    dirX = 1;
                    dirY = 0;
                } else {
                    dirY = -1;
                    dirX = 0;
                }
            }

            int maxNum = num;
            if (dirX > 0) {
                // num == W - 1 - x
                maxNum = Math.min(maxNum, W - 1 - x);
            } else if (dirX < 0) {
                // num = x
                maxNum = Math.min(maxNum, x);
            } else if (dirY > 0) {
                // num == H - 1 - y
                maxNum = Math.min(maxNum, H - 1 - y);
            } else if (dirY < 0) {
                // num = y
                maxNum = Math.min(maxNum, y);
            }
            x = x + maxNum * dirX;
            y = y + maxNum * dirY;
            if (maxNum < num) {
                rotate();
            }
            num -= maxNum;
        }
    }
    
    public int[] getPos() {
        return new int[] {x, y};
    }
    
    public String getDir() {
        if (dirX > 0) {
            return "East";
        }
        if (dirX < 0) {
            return "West";
        }
        if (dirY > 0) {
            return "North";
        }
        return "South";
    }
}

/**
 * Your Robot object will be instantiated and called as such:
 * Robot obj = new Robot(width, height);
 * obj.step(num);
 * int[] param_2 = obj.getPos();
 * String param_3 = obj.getDir();
 */