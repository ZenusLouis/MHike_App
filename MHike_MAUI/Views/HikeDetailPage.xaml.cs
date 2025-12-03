using MHike.Models;
using MHike.Services;
using Microsoft.Maui.Controls;

namespace MHike.Views;

public partial class HikeDetailPage : ContentPage
{
    private readonly Hike _hike;

    public HikeDetailPage(Hike hike)
    {
        InitializeComponent();
        _hike = hike;
        Title = hike.Name;
        Refresh();
    }

    private void Refresh()
    {
        NameLabel.Text = _hike.Name;
        LocationLabel.Text = $"Location: {_hike.Location}";
        LengthLabel.Text = $"Length: {_hike.LengthKm:F1} km";
        DifficultyLabel.Text = $"Difficulty: {_hike.Difficulty}";
        DescriptionLabel.Text = string.IsNullOrWhiteSpace(_hike.Description)
            ? "(No description)"
            : _hike.Description;
    }

    private async void OnEditClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new EditHikePage(_hike));
    }

    protected override void OnAppearing()
    {
        base.OnAppearing();
        Refresh();
    }

    private async void OnDeleteClicked(object sender, EventArgs e)
    {
        var confirm = await DisplayAlert("Delete", "Delete this hike?", "Yes", "No");
        if (!confirm) return;

        HikeDataStore.Hikes.Remove(_hike);
        await Navigation.PopAsync();
    }

    private async void OnAddObservationClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new AddObservationPage(_hike));
    }

    private async void OnViewObservationsClicked(object sender, EventArgs e)
    {
        await Navigation.PushAsync(new ObservationListPage(_hike));
    }
}
