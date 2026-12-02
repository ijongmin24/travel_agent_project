
$(document).ready(function() {
    $('.banner-slider').slick({
        prevArrow: $('#slide1-prev'),
        nextArrow: $('#slide1-next'),
    });
    $('.recommend-slider').slick({
        isInline: true,
        slidesToShow: 2,
        prevArrow: $('#slide2-prev'),
        nextArrow: $('#slide2-next'),
    });
});
