public class InMemoryScoreStorage implements HighScoreStorage{
    private int record=0;
    public int loadHighScore(){
        return record;
    }
    public void saveHighScore(int newRecord){
        if (newRecord > record) record=newRecord;
    }
}