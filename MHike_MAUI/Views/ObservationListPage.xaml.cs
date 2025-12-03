using MHike.Models;
using Microsoft.Maui.Controls;

namespace MHike.Views;

public partial class ObservationListPage : ContentPage
{
    private readonly Hike _hike;

    public ObservationListPage(Hike hike)
    {
        InitializeComponent();
        _hike = hike;
        Title = $"Observations - {hike.Name}";
        ObservationList.ItemsSource = _hike.Observations;
    }
}
