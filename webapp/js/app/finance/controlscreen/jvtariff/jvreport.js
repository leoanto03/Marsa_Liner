
app.filter('checkfunction', function () {
    return function (data, key) {
       
        var sum = parseFloat(data).toFixed(2);
         
        return sum;
    };
});
app.controller('jvReportModelControls', [ '$timeout','$scope', 'logger','$modalInstance','listJournalVoucherDTO', '$http','$state', function($timeout,$scope,logger, $modalInstance, listJournalVoucherDTO, $http,$state) {
    $scope.listJournalVoucherDTO=listJournalVoucherDTO;
    $scope.ok = function() {
       alert('test')
            $modalInstance.close();
        }
    $timeout(function() {
    $('#datetimepicker1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    }, 500);
} ]);


app.controller('jvReportModelControl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,listJournalVoucherDTO,ngDialog, $timeout) {
    $timeout(function() {
        $('#datetimepicker1').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
    $scope.data=listJournalVoucherDTO;
   
    $scope.confirm = function(){
      console.log($scope.data);
        ngDialog.close();
        
        angular.forEach($scope.data, function(row, index) {
            row.dataOfIssue=$('#dataOfIssue').val();
        });
        $scope.obj={
                listJournalVoucherDTO:$scope.data
        }
        
        $http.post('app/jvreport/insertjv',$scope.obj).success(function(datas) {
            if(datas.success == true){
                logger.logSuccess(datas.message);
            }else{
                logger.logError(datas.message);
            }
           
              }).error(function(datas) {
          });
    }
});
    
app.controller('jvReportCtri', function($scope, $controller,$stateParams, validationService, $rootScope, $http, logger, $log, 
        ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
    
    $scope.jvtariff={
            pol:'',
            customer:'',
            pod:'',
            slot:'',
            validTo:'',
            validFrom:'',
            jvtype:'',
            voyage:''
    }
    $scope.portList=[];
    $scope.slotList=[];
    $scope.customerList=[];
    $scope.reportData=[];
    $scope.voyageList=[];
    $scope.jvTypeList=[];
    $scope.reset=function(){
        $scope.reportData=[];
        $scope.jvtariff={
                pol:'',
                customer:'',
                pod:'',
                slot:'',
                validTo:'',
                validFrom:'',
                jvtype:'',
                voyage:''
        }
    }
    

    $('#voyage_id').selectivity({
        allowClear : true,
        items : [],
        placeholder : '',       
        showSearchInputInDropdown : false,
        multiple : true
    }) 


    
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.customerList = datas.lQuotationBean;
    }).error(function(data) {

    });
    
    $http.get('transbooking/request/slot').success(function(datas) {
        $scope.slotList = datas.slotList;
    }).error(function(data) {

    });
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.portList = datas;
        }).error(function(datas) {
    });
    
    $http.get('app/jvreport/voyage').success(function(datas) {
        $scope.voyageList = datas.lJvTariffBean;
        
        $('#voyage_id').selectivity({
            allowClear : true,
            items : $scope.voyageList,
            placeholder : '',       
            showSearchInputInDropdown : false,
            multiple : true
        }) 
        
        }).error(function(datas) {
    });
  
    
    
    $http.get('app/jvTariff/getJvPartner').success(function(datas) {
        $scope.jvPartnerList = datas.lJvTariffBean;
    }).error(function(data) {

    });
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $scope.listJournalVoucherDTO==[];
    $scope.allocateRev=function(){

        
        $scope.jvtariff.voyage=  $('#voyage_id').selectivity('val');
        if($scope.jvtariff.voyage!='' && $scope.jvtariff.voyage!=undefined ){
            var voyage =angular.copy($scope.jvtariff.voyage);
          //  $scope.jvtariff.voyage=$scope.jvtariff.voyage.join('\',\'');  
            $scope.jvtariff.voyage=voyage.join();  
        } else{
            $scope.jvtariff.voyage='';
            $scope.jvtariff.voyageId='';
        }
        
        $scope.jvtariff.validTo = $('#validTo').val();
        
        $scope.jvtariff.validFrom = $('#validFrom').val();
        
 
        
    
     $http.post('app/jvreport/showdata',$scope.jvtariff).success(function(datas) {
            if(datas.success == true){
                
                
                 
                $scope.listJournalVoucherDTO=datas.listJournalVoucherDTO;
               
               
                ngDialog.open({
            scope : $scope,
            template : 'jvrevenueallocation',
            controller : $controller('jvReportModelControl', {
                $scope : $scope,
                listJournalVoucherDTO : $scope.listJournalVoucherDTO
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
                
              
       }else{
                logger.logError(datas.message);
            }
           
              }).error(function(datas) {
          });
      
        
/*
        $http.post('app/jvreport/insert',$scope.jvtariff).success(function(datas) {
          if(datas.success == true){
              logger.logSuccess(datas.message);
          }else{
              logger.logError(datas.message);
          }
         
            }).error(function(datas) {
        });
      */
    
    }
    
    $scope.onSearch=function(){
        
        $scope.jvtariff.voyage=  $('#voyage_id').selectivity('val');
        if($scope.jvtariff.voyage!='' && $scope.jvtariff.voyage!=undefined ){
            var voyage =angular.copy($scope.jvtariff.voyage);
            $scope.jvtariff.voyage=$scope.jvtariff.voyage.join('\',\'');  
            $scope.jvtariff.voyage=voyage.join();  
        } else{
            $scope.jvtariff.voyage='';
            $scope.jvtariff.voyageId='';
        }
        
        $scope.jvtariff.validTo = $('#validTo').val();
        
        $scope.jvtariff.validFrom = $('#validFrom').val();



        $http.post('app/jvreport/jvReport',$scope.jvtariff).success(function(datas) {
          
            $scope.reportData = datas.lJvTariffBean;
            }).error(function(datas) {
        });
      
    }
    
 
$scope.excelRev=function(){  
  
        
        $scope.jvtariff.voyage=  $('#voyage_id').selectivity('val');
        if($scope.jvtariff.voyage!='' && $scope.jvtariff.voyage!=undefined ){
            $scope.jvtariff.voyage=$scope.jvtariff.voyage.join();  
            
        } else{
            $scope.jvtariff.voyage='';
        }
        
        $scope.jvtariff.validTo = $('#validTo').val();
        
        $scope.jvtariff.validFrom = $('#validFrom').val();


        var objWholeData = {

                 'lJvTariffBean'  : $scope.reportData,

            }; 
        
        console.log("jvREport");
        console.log(objWholeData);
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="JVReportRev"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.jvtariff.filename="JVReportRev"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post("app/jvreport/excelRev",$scope.jvtariff).success(function(response) {
            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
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
               

    }
 
    $scope.excelRevPq=function(){  
        
        $scope.jvtariff.voyage=  $('#voyage_id').selectivity('val');
        if($scope.jvtariff.voyage!='' && $scope.jvtariff.voyage!=undefined ){
           
        $scope.jvtariff.voyage=$scope.jvtariff.voyage.join();  
           
        $scope.jvtariff.validTo = $('#validTo').val();
        
        $scope.jvtariff.validFrom = $('#validFrom').val();
        
        var objWholeData = {

                 'lJvTariffBean'  : $scope.reportData,

            }; 
        
        console.log("jvREport");
        console.log(objWholeData);
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="JVReportRev"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.jvtariff.filename="JVReportRev"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post("app/jvreport/excelPqRev",$scope.jvtariff).success(function(response) {
            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/PQ Report.xlsx" download="PQ Report.xlsx"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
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
                } else{
            $scope.jvtariff.voyage='';
             logger.logError("Please select Voyage for Export!..");
        }
                
    }
    
    $scope.excel=function(){  
        
        $scope.jvtariff.voyage=  $('#voyage_id').selectivity('val');
        if($scope.jvtariff.voyage!='' && $scope.jvtariff.voyage!=undefined ){
            $scope.jvtariff.voyage=$scope.jvtariff.voyage.join();  
        } else{
            $scope.jvtariff.voyage='';
        }
        
        $scope.jvtariff.validTo = $('#validTo').val();
        
        $scope.jvtariff.validFrom = $('#validFrom').val();

        var objWholeData = {

                 'lJvTariffBean'  : $scope.reportData,

            }; 
        
        console.log("jvREport");
        console.log(objWholeData);
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="JVReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.jvtariff.filename="JVReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post("app/jvreport/excel",$scope.jvtariff).success(function(response) {
            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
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
                
}
    
});

app.controller('pqReportCtrl', function($scope, $controller,$stateParams, validationService, $rootScope, $http, logger, $log, 
        ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
	
	$scope.pqreport = {
		vesselCode: '',
		voyageCode: '',
		sector: '',
		voyage: '',
		quotevoyage:'',
		voyageCodes: [],
		filePath: '',
		fileName: '',
		fromDate: '',
		toDate: ''
	};
	
	$scope.filename = "";
	$scope.filepath = "";

	$scope.formreset = function() {
		$scope.pqreport = {
			vesselCode: '',
			voyageCode: '',
			sector: '',
			voyage: '',
			voyageCodes: [],
			filePath: '',
			fileName: '',
			fromDate: '',
			toDate: ''
		}
		$scope.getSectorList();
		$scope.cleardata('sector');
		$scope.cleardata('voyage');
	};
	
	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$('#fromdateDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$("#fromdateDate").on("dp.change", function(e) {
		$scope.pqreport.fromDate = $("#fromdate").val();
	});

	$('#todateDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$("#todateDate").on("dp.change", function(e) {
		$scope.pqreport.toDate = $("#todate").val();
	});

	$scope.sectorList = [];
	$scope.voyageList = [];

	$scope.getSectorList = function() {
		var url = 'app/salesrptavg/getService';
		$http.get(url).success(function(data) {
			$scope.sectorList = data;

			$timeout(function() {
				$("#sector").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						if ($scope.sectorList.length > 0) {
							$scope.pqreport.sector = '';
							angular.forEach($scope.pqreport.lsector, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.pqreport.sector = ct;
							});

							$scope.getvoyage();

						} else {
							$scope.pqreport.sector = '';
						}
					}
				});
				$("#sector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

		var url = 'app/salesrptavg/getVoyage';
		$http.get(url).success(function(data) {
			$scope.voyageList = data;

			$timeout(function() {
				$("#voyage").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						if ($scope.voyageList.length > 0) {
							$scope.pqreport.voyage = '';
							angular.forEach($scope.pqreport.lvoyage, function(item, key) {
								if (ct == "") {
									ct = item.id;
								} else {
									ct += "," + item.id ;
								}
								$scope.pqreport.voyage = ct;
							});
						} else {
							$scope.voyageList = [];
							$scope.pqreport.voyage = '';
						}
					}
				});
				$("#voyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.getSectorList();


	$scope.getvoyage = function() {

		var url = 'app/salesrptavg/getVoyageService?service=' + $scope.pqreport.sector;
		$http.get(url).success(function(data) {
			$scope.voyageList = data;

			$timeout(function() {
				$("#voyage").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						var withct = "";
						if ($scope.voyageList.length > 0) {
							$scope.pqreport.voyage = '';
							angular.forEach($scope.pqreport.lvoyage, function(item, key) {
								if (ct == "") {
									ct = item.id;
									withct = "'"+item.id+"'";
								} else {
									ct += "," + item.id;
									withct += ",'"+item.id+"'";
								}
								$scope.pqreport.voyage = ct;
								$scope.pqreport.quotevoyage = withct;
							});
						} else {
							$scope.voyageList = [];
							$scope.pqreport.voyage = '';
						}
					}
				});
				$("#voyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};



	$scope.excelRevPq = function() {


//		if ($scope.pqreport.voyage != '' && $scope.pqreport.voyage != undefined) {

			var d = new Date();
			var n = d.getMinutes();
			var s = d.getSeconds();
			var mon = Number(d.getMonth()) + 1;
			var day = d.getDate();
			var yr = d.getFullYear();
			var ms = d.getMilliseconds();

			$scope.filename = "PQ_Rev_Report" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

			$scope.pqreport.filename = "PQ_Rev_Report" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

			$http.post("app/jvreport/excelPqRev", $scope.pqreport).success(function(response) {
				
				if(response.success){
					$scope.filepath = response.filepath;
					
//				$('#exportXl').remove();
//				$('.btn-info').append('<div id="exportXl"></div>');
//				var file = '<a id="tbExcelExport" stype="display:none" href="filePath/"{{$scope.filename}} download={{$scope.filename}}></a>'
//
//				$('#exportXl').append(file);
				$("#tbPdfExport").bind('click', function() {
				});
				$('#tbPdfExport').simulateClick('click');
				
				} else {
					logger.logError("Error Please Try Again");
				}

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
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
//		} else {
//			$scope.jvtariff.voyage = '';
//			logger.logError("Please select Voyage for Export!..");
//		}

	}
    	
});

  