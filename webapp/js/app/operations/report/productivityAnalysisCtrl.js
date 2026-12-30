'use strict';
app.controller('productivityAnalysisCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog,
	$modal, $location, $sce, $filter, $timeout) {


	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;
	$scope.searchList = [];
	$scope.yearList = [];
	$scope.weekList = [];

	$scope.paData = {
		year: '',
		week: '',
		filePath: '', fileName: ''
	}

	/* Formula legend shown behind the info icon - keep in sync with
	   fn_productivity_analysis() and ProductivityAnalysisDAOImpl */
	$scope.showFormula = false;
	$scope.formulaList = [
		{ column: 'ETA/ATA', formula: 'Vessel Arrived Harbour (Vessel Arrival entry)' },
		{ column: 'PILOT ON BOARD', formula: 'Pilot On Board (Vessel Arrival entry)' },
		{ column: 'BERTHED', formula: 'Berthed (Vessel Arrival entry)' },
		{ column: 'OPS COMMENCED', formula: 'Commenced Loading (Vessel Departure entry)' },
		{ column: 'OPS COMPLETED', formula: 'Completed Loading (Vessel Departure entry)' },
		{ column: 'UNBERTHED/SAILED', formula: 'Vessel Sailed (Vessel Departure entry)' },
		{ column: 'BERTHING DELAY', formula: 'Pilot On Board - ETA/ATA  (hrs)' },
		{ column: 'PORT STAY', formula: 'Vessel Sailed - ETA/ATA  (hrs)' },
		{ column: 'BERTH STAY', formula: 'Vessel Sailed - Berthed  (hrs)' },
		{ column: 'OPS HRS', formula: 'Ops Completed - Ops Commenced  (hrs)' },
		{ column: 'DISCHARGE MOVES', formula: 'Discharge moves booked for the voyage at that port' },
		{ column: 'EXPORT MOVES', formula: 'Export (load) moves booked for the voyage at that port' },
		{ column: 'MOVES', formula: 'Discharge Moves + Export Moves' },
		{ column: 'BMPH', formula: 'Moves / Ops Hrs   (berth moves per hour; 0 when Ops Hrs is 0)' },
		{ column: 'NO. OF CRANES', formula: 'Number of cranes entered in the Vessel Departure entry for that port call' },
		{ column: 'CMPH', formula: 'BMPH / No. of Cranes   (crane moves per hour; 0 when no crane is entered)' }
	];


	var d = new Date();
    var n = d.getFullYear();
    var data = {};
    for(var i=n-5;i<=n+3;i++){
        data = {
                id:i.toString(),
                text:i.toString()
        };
        $scope.yearList.push(data);
    }
   
	$http.get('app/productivityAnalysis/weekYear').success(function(datas) {
		$scope.weekList = datas.lWeekList;

	}).error(function(datas) {
	});


	$scope.excelExport = function(bean) {
		if ($scope.paData.year != '' && $scope.paData.year != undefined) {
			if ($scope.paData.week != '' && $scope.paData.week != undefined) {
				$http.post('app/productivityAnalysis/generateExcelReport', $scope.paData).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Report Exported successfully!");
						$scope.paData.filePath = "filePath/" + data.fileName;
						$scope.paData.fileName = data.fileName;
						$timeout(function() { $('#excelExportProductivity').simulateClick('click') }, 100);
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please Select Week For Export");
			}
		} else {
			logger.logError("Please Select Year For Export");
		}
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
