public class InMemoryScoreStorage implements HighScoreStorage{
    private int record=0;
    public int loadHighScore(){
        return record;
    }
    public void saveHighScore(int newRecord){
        record=newRecord;
    }
}