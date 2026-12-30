'use strict';
app.controller('schedulerCheckReportsCtrl', function($scope, $http, logger, $timeout) {

    $scope.scheduleCheck = {
            pol : '',
            pod : '',
            slot : '',
            customer : '',
            fromDate : '',
            toDate : '',
            options : '',
            polList : [],
            podList : [],
            lpol :'',
            lpod:''
    }
    
    /*$('#validfromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validtoDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })*/
	
	$("#pol").multiselect({
		maxHeight : 200,
		width : 412,
		includeSelectAllOption : true,
		disableIfEmpty : true,
	});
	
	$("#pod").multiselect({
		maxHeight : 200,
		width : 412,
		includeSelectAllOption : true,
		disableIfEmpty : true,
	});
	
	$("#multiselect-button").addClass("width_100 input-sm line-height-5");
		
	$scope.formreset = function() {
		$scope.scheduleCheck = {
			lpol: '',
			validfromDate: '',
			validfromDate: ''
		}
		$scope.cleardata('lpol');
	};

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}
    $scope.$watch('scheduleCheck.toDate', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
            var fromDate =  stringToDate($scope.scheduleCheck.fromDate,"dd/mm/yyyy","/");
            var toDate =  stringToDate(newValue,"dd/mm/yyyy","/");            
            if (fromDate <= toDate) {
            } else {
                $scope.scheduleCheck.toDate = '';
                logger.logError("To date should not greater than From date");
            }
        }
    });
		
	$scope.exportExcel1 = function(bean) {
        //$scope.scheduleCheck.fromDate = $('#fromDate').val();
        //$scope.scheduleCheck.toDate = $('#toDate').val();
		if ($scope.scheduleCheck.fromDate != null && $scope.scheduleCheck.fromDate != '' && $scope.scheduleCheck.fromDate != undefined && $scope.scheduleCheck.toDate != null && $scope.scheduleCheck.toDate != '' && $scope.scheduleCheck.toDate != undefined) {
			var fromDate =  stringToDate($scope.scheduleCheck.fromDate,"dd/mm/yyyy","/");
			var toDate =  stringToDate($scope.scheduleCheck.toDate,"dd/mm/yyyy","/");            
			if (fromDate <= toDate) {
			} else {
				logger.logError("To date should not greater than From date");
				$scope.scheduleCheck.toDate = '';
			}
		}
        if ( ($scope.scheduleCheck.lpolList != null && $scope.scheduleCheck.lpolList != '' && $scope.scheduleCheck.lpolList != undefined) && ($scope.scheduleCheck.fromDate != null && $scope.scheduleCheck.fromDate != '' && $scope.scheduleCheck.fromDate != undefined && $scope.scheduleCheck.toDate != null && $scope.scheduleCheck.toDate != '' && $scope.scheduleCheck.toDate != undefined) ) {
            var pol=""; 
            if($scope.polList.length>0){   
                $scope.scheduleCheck.pol ='';
                angular.forEach($scope.scheduleCheck.lpolList, function (item, key) {
                    if(pol==""){
                        pol = "'"+item.id+"'";
                    }else{
                        pol +=",'"+ item.id+"'";
                    }       
                    $scope.scheduleCheck.pol = pol;
                });
            }else{
                $scope.scheduleCheck.pol = '';
            }
            $http.post('app/scheduleCheck/ExportExcel', $scope.scheduleCheck).success(function(response) {
                if(response){
                    debugger;
                    $("#scheduleCheckReport").bind('click', function() {
                    });
                    $('#scheduleCheckReport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
                
            }).error(function(response) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Port and date should be selected");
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

    
    function stringToDate(_date,_format,_delimiter)
    {
                var formatLowerCase=_format.toLowerCase();
                var formatItems=formatLowerCase.split(_delimiter);
                var dateItems=_date.split(_delimiter);
                var monthIndex=formatItems.indexOf("mm");
                var dayIndex=formatItems.indexOf("dd");
                var yearIndex=formatItems.indexOf("yyyy");
                var month=parseInt(dateItems[monthIndex]);
                month-=1;
                var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                return formatedDate;
    }
	
	$scope.getDropDownList = function() {
		$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
			$scope.polList = datas;
			
			$timeout(function() { 
				$("#lpol").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct=""; 
						if($scope.polList.length>0){   
							$scope.vesselReport.pol ='';
							angular.forEach($scope.vesselReport.lpolList, function (item, key) {
								if(ct==""){
									ct = "'"+item.id+"'";
								}else{
									ct +=",'"+ item.id+"'";
								}       
								$scope.vesselReport.pol = ct;
							});
						}else{
							$scope.vesselReport.pol = '';
						}
					}
				});
				$("#lpol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
				
			}, 2, false);
			
			$timeout(function() { 
				$("#lpod").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct=""; 
						if($scope.polList.length>0){   
							$scope.vesselReport.pod ='';
							angular.forEach($scope.vesselReport.lpod, function (item, key) {
								if(ct==""){
									ct = "'"+item.id+"'";
								}else{
									ct +=",'"+ item.id+"'";
								}       
								$scope.vesselReport.pod = ct;
							});
						}else{
							$scope.vesselReport.pod = '';
						}
					}
				});
				$("#lpod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
				
			}, 2, false);
		}).error(function(data) {
		});
		
	}
	$scope.getDropDownList();
	
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.subGroupList = [];
	$scope.companyList = [];
	$scope.fileName = '';
		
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

