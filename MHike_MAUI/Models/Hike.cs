using System.Collections.ObjectModel;

namespace MHike.Models;

public class Hike
{
    private static int _nextId = 1;

    public int Id { get; set; }

    public string Name { get; set; } = string.Empty;
    public string Location { get; set; } = string.Empty;
    public double LengthKm { get; set; }
    public string Difficulty { get; set; } = string.Empty;
    public string Description { get; set; } = string.Empty;

    public ObservableCollection<Observation> Observations { get; } = new();

    public Hike()
    {
        Id = _nextId++;
    }

    public override string ToString() => $"{Name} ({LengthKm:F1} km)";
}
