public class MeetingRoomScheduler{
    private static final int OCCURRENCES = 20;
    private static final class Occurrence{
        final String bookingId;
        final int employeeId;
        final int roomId;
        final long start;
        final long end;

        Occurrence(String bookingId, int employeeId, int roomId, long start, long end) {
            this.bookingId = bookingId;
            this.employeeId = employeeId;
            this.roomId = roomId;
            this.start = start;
            this.end = end;
        }

        String format() {
            return bookingId + "-" + start + "-" + end;
        }
    }

    private final Map<String, List<Occurrence>> bookings = new HashMap<>();

    private final List<TreeMap<Long, Occurrence>> roomSchedules = new ArrayList<>();
    private final List<TreeSet<Occurrence>> employeeSchedules = new ArrayList<>();

    private final int roomsCount;
    private final int employeesCount;

    public MeetingRoomScheduler(int roomCount, int employeeCount){
        this.roomsCount = roomsCount;
        this.employeesCount = employeesCount;

        Comparator<Occurrence> byStart = Comparator
        .<Occurrence>comparingLong(o -> o.start)
        .thenComparing(o -> o.bookingId)
        .thenComparing(o -> o.roomId)

        for (int i = 0; i < roomsCount; i++) roomSchedules.add(new TreeMap<>());
        for (int i = 0; i < employeesCount; i++) employeeSchedules.add(new TreeSet<>(byStart));
    }

    private static boolean overlaps(TreeMap<Long, Occurrence> schedule, long start, long end){
        Map.Entry<Long, Occurrence> before = schedule.floorEntry(start);
        if (before != null && before.getValue().end >= start) return true;
        Map.Entry<Long, Occurrence> after = schedule.ceilingEntry(start);
        return after != null && after.getKey() <= end;
    }

    public synchronized boolean bookRoom(String bookingId, int employeeId, int roomId, int startTime, int duration, int repeatDuration){
        if (bookingId == null || bookingId.trim().isEmpty() || bookings.containsKey(bookingId)) return false;
        if (employeeId < 0 || employeeId >= employeesCount || roomId < 0 || roomId >= roomsCount) return false;
        if (startTime < 0 || duration <= 0) return false;
        if (repeatDuration <= 0 || duration >= repeatDuration) return false;

        TreeMap<Long, Occurrence> schedule = roomSchedules.get(roomId);

        
    }

    public synchronized List<Integer> getAvailableRooms(int startTime, int endTime){

    }

    public synchronized boolean cancelBooking(String bookingId){

    }

    public synchronized List<String> listBookingsForRoom(int roomId, int n){

    }

    public synchronized List<String> listBookingsForEmployee(int employeeId, int n){

    }

    public static void main(String[] args){

    }
}