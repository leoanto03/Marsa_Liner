'use strict';
/* Controllers */
app.controller('SearchScreenCtrl', function($scope, toaster, $rootScope, $http, $location, $interval, logger, utilsService, $state,
	sharedProperties, $window, $notification, $timeout, validationService) {


	$('#screenId').selectivity({
		ajax: {
			url: 'app/commonUtility/getForms',
			dataType: 'json',
			minimumInputLength: 3,
			maximumInputLength: 10,
			quietMillis: 250,

			params: function(term, offset) {
				if (!isNaN(Number(term)) || term.length <= 20) {
					return {
						form: term,
						page: 1 + Math.floor(offset / 30)
					};
				} else {

				}

			},
			processItem: function(item) {
				return {
					id: item.id,
					text: item.text
				};
			},
			results: function(data, offset) {
				return {
					results: data,
					more: (offset + data.length > data.total_count)
				};
			}
		},
		allowClear: true,
		placeholder: ' ',
		showSearchInputInDropdown: false,
		templates: {
			resultItem: function(item) {
				return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>');
			}
		}
	});

	$('#screenId').on('selectivity-selected', function(obj) {
		$scope.goScreen = obj.id;
		$state.go(obj.id);
	});
	$('#screenId').find(':text').blur(function() {
		var value = $(this).val();
		if (!angular.isDefined(value)) {
			$scope.goScreen = '';
		}
	});

	$scope.$watch('goScreen', function(newValue, oldValue) {
		$state.go(newValue);
	});
	

    
});

