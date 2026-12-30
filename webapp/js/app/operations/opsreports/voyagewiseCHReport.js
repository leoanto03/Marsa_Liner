'use strict';
app.controller('voyagewiseCHCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, $timeout) {

	$scope.robreport = {
		fromDate: '',
		toDate: '',
		formCode: '',
		sectorId: '',
		sectorCode: '',
		objSectorCodes: [],
		filePath: '',
		fileName:''
	}


	$http.get('app/freightmanifest/service').success(function(data) {
		// alert("Service");
		console.log("sector");
		$scope.sectorList = [];
		console.log(data);
		$scope.sectorList = data;
		//      $scope.freightManifest.sectorId = data[0].sectorName;         
		$timeout(function() {

			$("#txtGroupCode").multiselect({
				maxHeight: 300,
				maxWidth: 400,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					debugger;
					var sectorCodes = "";
					if ($scope.robreport.objSectorCodes.length > 0) {
						angular.forEach($scope.robreport.objSectorCodes, function(item, key) {
							debugger;
							if ($scope.robreport.objSectorCodes.length > 0) {
								debugger;
								if ($scope.robreport.objSectorCodes[key] != undefined) {

									var companyCode = item.id;

									if (sectorCodes == "") {
										sectorCodes = "'"+item.id+"'";
									} else {
										sectorCodes += "," + "'"+item.id+"'";
									}
									$scope.robreport.sectorId = sectorCodes;
								}
							}
						});
					} else {
						$scope.robreport.sectorId = '';
					}
					console.log($scope.robreport.sectorId);
				}
			});
			$("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

		}, 1, false);

	}).error(function(data) {
	});

	$scope.exportVoyageCosting = function(bean) {

		$scope.robreport.filePath = "filePath/VoyageWiseCHReport.xlsx";
		$scope.robreport.fileName = "VoyageWiseCHReport.xlsx";
		
		if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate != "" && bean.toDate != null && bean.toDate != undefined && bean.toDate != "") {
			//if (bean.sectorId != null && bean.sectorId != undefined & bean.sectorId != "") {
				
				var url = 'voyageWiseCH/excelexport?fromDate=' + bean.fromDate + '&toDate=' + bean.toDate + '&service=' + bean.sectorId;
				$http.get(url).success(function(data) {
					if (data.success == true) {
						/*$('#voyCostXLExport').remove();
						$("#voyCostXLExport").bind('click', function() {
						});
						$('#voyCostXLExport').simulateClick('click');*/
						$('#excel_export').on('click', '#voyCostXLExport', function() {
							downloadFile();
						});
						
						downloadFile();
						
						logger.logSuccess("Report Exported successfully!");
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
		/*	}
			else {
				logger.logError("Please select Service");
			}*/
		} else {
			logger.logError("Please select From date and To Date");
		}
	}

	function downloadFile() {
		// Remove existing export element if any
		$('#excel_export').remove();
		// Append a new div for export
		$('.excel').append('<div id="excel_export"></div>');

		// Create anchor element dynamically with a new href
		var file = '<a id="voyCostXLExport" style="display: none" href="filePath/VoyageWiseCHReport.xlsx" download="VoyageWiseCHReport.xlsx"></a>';

		// Append the anchor to the export div
		$('#excel_export').append(file);

		// Trigger the download by simulating a click
		$('#voyCostXLExport')[0].click();
	}
	

	$scope.reset = function() {
		$scope.robreport.fromDate = "";
		$scope.robreport.toDate = "";
	}
	
	  $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }

});