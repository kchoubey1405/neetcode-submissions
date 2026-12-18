class Twitter {
    Map<Integer,User> userMap;
    int timeCounter;
    public Twitter() {
        userMap = new HashMap<>();
        timeCounter=0;
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!userMap.containsKey(userId)){
            userMap.put(userId,new User(userId));
        }
        User user = userMap.get(userId);
        user.addTweet(new Tweet(timeCounter++,tweetId));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        if(!userMap.containsKey(userId)){
            return new ArrayList<>();
        }
        PriorityQueue<Tweet> q = new PriorityQueue<>();
        User user = userMap.get(userId);
        for(int followerId:user.followers){
            int count = 0;
            for(Tweet t:userMap.get(followerId).tweets){
                q.offer(t);
                count++;
                if(count>10) break;
            }
        }
        List<Integer> result = new ArrayList<>();
        int index=0;
        while(!q.isEmpty() && index<10){
            result.add(q.poll().tweetId);
            index++;
        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        if(!userMap.containsKey(followerId)){
            userMap.put(followerId,new User(followerId));
        }
        if(!userMap.containsKey(followeeId)){
            userMap.put(followeeId,new User(followeeId));
        }
        User user = userMap.get(followerId);
        user.addFollower(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!userMap.containsKey(followerId) || !userMap.containsKey(followeeId)){
            return;
        }
        User user = userMap.get(followerId);
        user.removeFollower(followeeId);
    }
}
class User{
    int userId;
    Set<Integer> followers;
    List<Tweet> tweets;
    User(int userId){
        this.userId = userId;
        followers = new HashSet<>();
        followers.add(userId);
        tweets = new ArrayList<>();
    }
    public void addTweet(Tweet t){
        tweets.add(0,t);
    }
    public void addFollower(int followeeId){
        followers.add(followeeId);
    }
    public void removeFollower(int followeeId){
        followers.remove(followeeId);
    }
}
class Tweet implements Comparable<Tweet>{
    int tweetId;
    int time;
    Tweet(int t,int id){
        this.time = t;
        this.tweetId = id;
    }
    public int compareTo(Tweet t){
        return t.time-this.time;
    }
}
