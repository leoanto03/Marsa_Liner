app.controller('bunkerConsumptionReport', function($timeout,$scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) 
        {
    
    
    
    $scope.bunkerCon = {
           
            fromdate : '',            
            todate : '',
            vessel:'',          
            voyage:'',
            sector:'',
            filePath:'',
            fileName:'',
            vesselName:''
            
        }
    

    $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#fromdateDate").on("dp.change", function(e) {
        $scope.bunkerCon.fromdate = $("#fromdate").val();
    });

    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#todateDate").on("dp.change", function(e) {
        $scope.bunkerCon.todate = $("#todate").val();
    });

	$("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }

    
    var url = 'bunkerReport/vessel?formCode='+$('#form_code_id').val();
    $http.get(url).success(function(data) {
        $scope.vesselList = data.vesselList;
        
        
            $timeout(function() { // You might need this timeout to be sure its
                // run after DOM render.
                $("#vessel_id").multiselect({
                    maxHeight : 200,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search',
                    onChange : function(element, checked) {
                        console.log(element);
                        var ct = "";
                        if ($scope.vesselList.length > 0) {
                            console.log($scope.bunkerCon.vesselName);
                            angular.forEach($scope.bunkerCon.vesselName, function(item, key) {
                                if (ct == "") {
                                    ct = item.id;
                                } else {
                                    ct += "," + item.id;
                                }
                                $scope.bunkerCon.vesselName = ct;
                            });
                        }

                        else {
                            $scope.vesselList = [];
                            $scope.vesselList = 'Select';
                        }
                    }
                });
                $("#vessel_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
            }, 2, false);
    });
    
    var url = 'bunkerReport/serviceList';
    $http.get(url).success(function(data) {
        $scope.serviceList = data.serviceList;
    });
    
    $scope.submit = function() {

        $http.post('app/transRevRpt/accountPosting', $scope.bunkerCon).success(function(data) {      
            $scope.rowCollection = data.ltransAccountPostingBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    

    $scope.voyageList = [];
   /* $scope.$watch('bunkerCon.vessel', function(newValue, oldValue) {
        $scope.bunkerCon.voyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyage', newValue).success(function(data) {
                $scope.voyageList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.voyageList = [];
            $scope.bunkerCon.voyage = '';
        }
    });*/
    
    
    $scope.$watch('bunkerCon.vessel', function(newValue, oldValue) {
        angular.forEach($scope.vesselList, function(row, value) {

            if(row.id == newValue)
                $scope.bunkerCon.vesselName = row.text.split('-')[1];
        });
        //$scope.bunkerReport.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVesselNew($scope.bunkerReport.vesselId);
        }
    });
    

 $scope.exportData = function() {
     
     $scope.bunkerCon.filePath="filePath/BunkerConsumptionReport.xlsx";
     $scope.bunkerCon.fileName="BunkerConsumptionReport.xlsx";
     
      var url = 'bunkerReport/exportConsumptionExcel?vessel='+$scope.bunkerCon.vesselName +'&sector='+$scope.bunkerCon.sector+'&fromDate='+$scope.bunkerCon.fromdate+'&toDate='+$scope.bunkerCon.todate;
     $http.get(url).success(function(data) {
         console.log(data);
         console.log(data.fileName);
         if (data.success == true) {
             logger.logSuccess(data.message);
             $("#bunCostXLExport").bind('click', function() {
             });
             $('#bunCostXLExport').simulateClick('click');
         } else {
         	logger.logError(data.message);
		}
     }).error(function(data) {
         logger.logError("Error Please Try Again");
     });
    
   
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





