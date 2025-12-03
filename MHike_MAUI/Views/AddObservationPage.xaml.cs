using MHike.Models;
using Microsoft.Maui.Controls;

namespace MHike.Views;

public partial class AddObservationPage : ContentPage
{
    private readonly Hike _hike;

    public AddObservationPage(Hike hike)
    {
        InitializeComponent();
        _hike = hike;
        HikeTitleLabel.Text = $"Hike: {hike.Name}";

        DatePicker.Date = DateTime.Now.Date;
        TimePicker.Time = DateTime.Now.TimeOfDay;
    }

    private async void OnSaveClicked(object sender, EventArgs e)
    {
        var date = DatePicker.Date;
        var time = TimePicker.Time;
        var dt = date + time;

        var obs = new Observation
        {
            DateTime = dt,
            Weather = WeatherEntry.Text ?? string.Empty,
            AnimalsSeen = AnimalsEntry.Text ?? string.Empty,
            Vegetation = VegetationEntry.Text ?? string.Empty,
            Notes = NotesEditor.Text ?? string.Empty
        };

        _hike.Observations.Add(obs);

        await DisplayAlert("Saved", "Observation saved.", "OK");
        await Navigation.PopAsync();
    }
}
