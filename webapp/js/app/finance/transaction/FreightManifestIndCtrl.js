'use strict';
app.controller('freightManifestIndCtrl', function($templateCache, $timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, utilsService) {

	$('#tb_fromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$('#tb_toDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$scope.companyCodes = '';


	$scope.freightManifestInd = {
		companyCode: '',
		fromDate: '',
		toDate: '',
		extbcheck: false
	};

	$scope.formreset = function() {
		$scope.freightManifestInd = {
			companyCode: '',
			fromDate: '',
			toDate: '',
			extbcheck: false
		};
		$scope.cleardata('txtCompanyCode');

	};

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.companyList = [];
	$("#txtCompanyCode").multiselect({
		maxHeight: 200,
		includeSelectAllOption: true,
		disableIfEmpty: true,
		enableCaseInsensitiveFiltering: true,
		onDropdownHide: function(event) {

		}
	});

	$scope.getDropDownList = function() {

		$("#txtCompanyCode").multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
		$('#txtCompanyCode').multiselect('deselectAll', false);
		$('#txtCompanyCode').multiselect('updateButtonText');
		$("#txtCompanyCode").multiselect('rebuild');

		$http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
			debugger;
			$scope.companyList = datas;
			$timeout(function() {
				$('#txtCompanyCode').multiselect('deselectAll', false);
				$('#txtCompanyCode').multiselect('updateButtonText');
				$("#txtCompanyCode").multiselect('rebuild');

			}, 2, false);
			$("#multiselect-button").addClass("width_100 input-sm line-height-5");
		}).error(function(datas) {
		});

	};

	$scope.getDropDownList();

	$scope.exportExcel = function() {
		$scope.freightManifestInd.extbcheck = true;

		$scope.freightManifestInd.fromDate = $('#fromDate').val();
		$scope.freightManifestInd.toDate = $('#toDate').val();
		$scope.freightManifestInd.companyCode = '';

		$scope.freightManifestInd.companyCode = '';
		if ($scope.companyCodes.length > 0) {
			$scope.freightManifestInd.companyCode = $scope.companyCodes.join(",");
		}
		console.log($scope.freightManifestInd.companyCode);
		if ($scope.freightManifestInd.toDate != '' && $scope.freightManifestInd.fromDate != '' /*&& $scope.freightManifestInd.companyCode !=''*/) {
			$http.post('app/freightManifestInd/exportExcel', $scope.freightManifestInd).success(function(data) {
				if (data) {
					debugger;
					$("#FMINDExport").bind('click', function() {
					});
					$('#FMINDExport').simulateClick('click');
					logger.logSuccess("Exported successfully!");
					$scope.freightManifestInd.extbcheck = false;
				} else {
					logger.logSuccess("Failed to export");
					$scope.freightManifestInd.extbcheck = false;
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
				$scope.freightManifestInd.extbcheck = false;
			});
		} else {
			if ($scope.freightManifestInd.toDate == '' && $scope.freightManifestInd.fromDate == '') {
				logger.logError("Please select valid date range");
			}
		}
	};
	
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