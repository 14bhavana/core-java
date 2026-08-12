class LockerRunner {
    public static void main(String[] args) {
        
		Locker l1 = new Locker("Steel", "Blue", 180.0, 90.0, 45.0, "Wardrobe", "KeyLock", 4, "Modern", "Matte");
                l1.lockerDetails();
		Locker l2 = new Locker("Iron", "Black", 160.0, 80.0, 40.0, "Storage", "CombinationLock", 3, "Classic", "Glossy");
         l2.lockerDetails();
		
		
		
		Locker l3 = new Locker("Aluminium", "Silver", 170.0, 85.0, 42.0, "Office", "DigitalLock", 5, "Minimal", "Polished");
          l3.lockerDetails();
    }
}
