using System.Collections.ObjectModel;
using MHike.Models;

namespace MHike.Services;

public static class HikeDataStore
{
    public static ObservableCollection<Hike> Hikes { get; } = new();

    static HikeDataStore()
    {
        Hikes.Add(new Hike
        {
            Name = "Forest loop",
            Location = "Da Lat",
            LengthKm = 8.5,
            Difficulty = "Medium",
            Description = "A loop through pine forest with gentle hills."
        });

        Hikes.Add(new Hike
        {
            Name = "Coastal path",
            Location = "Vung Tau",
            LengthKm = 5.0,
            Difficulty = "Easy",
            Description = "Nice seaside hike, good for sunset."
        });
    }
}
