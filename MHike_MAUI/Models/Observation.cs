using System;

namespace MHike.Models;

public class Observation
{
    public DateTime DateTime { get; set; }
    public string Weather { get; set; } = string.Empty;
    public string AnimalsSeen { get; set; } = string.Empty;
    public string Vegetation { get; set; } = string.Empty;
    public string Notes { get; set; } = string.Empty;

    public string Title => DateTime.ToString("g");
}
