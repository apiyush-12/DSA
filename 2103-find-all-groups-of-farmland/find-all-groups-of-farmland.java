class Solution {
    public int[][] findFarmland(int[][] land) {
        int rowCount = land.length;
        int columnCount = land[0].length;
        List<int[]> farmlandGroups = new ArrayList<>();
        for(int r = 0; r<rowCount; r++){
            for(int c=0; c<columnCount; c++){
                if(land[r][c] == 0) continue;
                boolean hasFarmlandAbove = r > 0 && land[r-1][c] == 1;
                boolean hasFarmlandLeft = c > 0 && land[r][c-1] == 1;
                if(hasFarmlandAbove || hasFarmlandLeft) continue;
                int bottomRow = r;
                while(bottomRow+1 < rowCount && land[bottomRow+1][c] == 1){
                    bottomRow++;
                }
                int rightC = c;
                while(rightC +1 < columnCount && land[r][rightC+1] == 1){
                    rightC++;
                }
                int[] groupCorners = new int[] {r, c, bottomRow, rightC};
                farmlandGroups.add(groupCorners);
            }
        }
        return farmlandGroups.toArray(new int[0][]);
    }
}