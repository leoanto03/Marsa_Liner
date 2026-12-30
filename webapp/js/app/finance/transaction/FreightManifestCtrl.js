

     'use strict';
     app.controller('freightManifestCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, $timeout,
             utilsService,$filter,sharedProperties,setFreightManifestObj) {

        $scope.vesselList = [];
        $scope.slotList = [];
        $scope.serviceList = [];
        $scope.polList = [];
        $scope.mloList = [];
        $scope.fpodList = [];
        $scope.portList = [];
        $scope.potList1 = [];
        $scope.potList2 = [];
        $scope.potList3 = [];
        $scope.validated = false;
        $scope.handson;
        $scope.globalPOD = [];
      
        $scope.freightManifest1={};
        $scope.freightManifest = {
            vesselId : '',
            vesselName : '',
            slotId : '',
            slotAc : '',
            subSlotCode:'',
            pol : '',
            pod : '',            
            sectorName : '',      
            mloId:'',
            sailingFromDate:'',
            sailingToDate:'',
            voucherFromDate:'',
            voucherToDate:'',
            voyageNo : '',
            sectorId : '',
            invoiceNo:'',
            quotation :'',
            polList:[],
            podList:[]
            
        };
        
        $('#sailing_from_date').datetimepicker({
            format : 'DD/MM/YYYY'
        });
        
        $('#sailing_to_date').datetimepicker({
            format : 'DD/MM/YYYY'
        });
        $('#voucher_from_date').datetimepicker({
            format : 'DD/MM/YYYY'
        });
        
        $('#voucher_to_date').datetimepicker({
            format : 'DD/MM/YYYY'
        });
        $scope.getInitPolMulti = function() {
        $("#pol").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onDropdownHide: function (event) {
                $scope.getMloByPort();
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        }
        $scope.getInitPolMulti();
        $scope.getInitPodMulti = function() {
        $("#pod").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onDropdownHide: function (event) {
                $scope.getMloByPort();
            }
          });
        $("#pod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
        $scope.getInitPodMulti();
        $scope.resetFM=function(){
            $scope.freightManifest = {
                    vesselId : '',
                    vesselName : '',
                    slotId : '',
                    slotAc : '',
                    pol : '',
                    pod : '',            
                    sectorName : '',  
                    subSlotCode:'',
                    mloId:'',
                    sailingFromDate:'',
                    sailingToDate:'',
                    voucherFromDate:'',
                    voucherToDate:'',
                    voyageNo : '',
                    sectorId : '',
                    invoiceNo:'',
                    quotation :'',
                    polList:[],
                    podList:[]
                    
                };
            $http.get('app/freightmanifest/allPort').success(function(datas) {
                console.log("all port list");
                console.log(datas);
                $scope.polList= datas;                
                $timeout(function() {
                    $('#pol').multiselect('deselectAll', false);
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                    
                    $('#pod').multiselect('deselectAll', false);
                    $('#pod').multiselect('updateButtonText');
                    $("#pod").multiselect('rebuild');
                }, 2, false);
            }).error(function(data) {
            });        }
        
       
        
        $scope.$watch('freightManifest.vesselId', function(newValue, oldValue) {
            console.log("voyage list");
            $scope.voyageList=[];
            if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageList?vesselCode='+$scope.freightManifest.vesselId).success(function(data) {
                    console.log(data);
                    $scope.voyageList = data;
                }).error(function(data) {
                });
                
                var data = $filter('filter')($scope.vesselList, {
                    id : $scope.freightManifest.vesselId
                },true)[0];
                $scope.freightManifest.vesselName=data.text;
                
                console.log("Data");
                console.log(data);
			} else {

				if ($scope.freightManifest.vesselId == undefined || $scope.freightManifest.vesselId == '') {
					$scope.freightManifest.voyageNo = '';
				}
			}
       });
        $scope.$watch('freightManifest.voyageNo', function(newValue, oldValue) {
            console.log("Customer list");
            debugger;
            $scope.mloList=[];
            if (newValue != '' && newValue != undefined) {
                $http.get('app/freightmanifest/mlo?voyage='+$scope.freightManifest.voyageNo+'&polList='+$scope.freightManifest.polList+'&podList='+$scope.freightManifest.podList).success(function(datas) {
                    $scope.mloList = datas;
                    }).error(function(data) {
                    });
                $http.get('app/freightmanifest/getServiceForVoyage?voyage='+$scope.freightManifest.voyageNo).success(function(datas) {
                    $scope.freightManifest.sectorId= datas.sectorId;
                    }).error(function(data) {
                    });
                $http.get('app/loadingSummary/voyagePort?voyageCode='+$scope.freightManifest.voyageNo).success(function(datas) {
                    $scope.polList= datas.listPolList;
                    $scope.podList= datas.listPodList;
                    console.log(datas.listPolList);
                    console.log(datas.listPodList);
                    $timeout(function() {
                        $('#pol').multiselect('deselectAll', false);
                        $('#pol').multiselect('updateButtonText');
                        $("#pol").multiselect('rebuild');
                        
                        $('#pod').multiselect('deselectAll', false);
                        $('#pod').multiselect('updateButtonText');
                        $("#pod").multiselect('rebuild');
                    }, 2, false);
                    }).error(function(data) {
                    });
                
                //'app/loadingSummary/voyagePort?voyageCode=' + voyageCode
            }  else {

				if ($scope.freightManifest.voyageNo == undefined || $scope.freightManifest.voyageNo == '') {
					$scope.freightManifest.sectorId = '';
					$scope.freightManifest.polList = [];
					$scope.freightManifest.podList = [];
					$scope.freightManifest.mloId = '';

					$http.get('app/freightmanifest/mlo?voyage=' + $scope.freightManifest.voyageNo + '&polList=' + $scope.freightManifest.pol + '&podList=' + $scope.freightManifest.pod).success(function(datas) {
						$scope.mloList = datas;
					}).error(function(data) {
					});

					$http.get('app/freightmanifest/allPort').success(function(datas) {
						console.log("all port list");
						console.log(datas);
						$scope.polList = datas;
						$scope.podList = datas;
						$timeout(function() {
							$('#pol').multiselect('deselectAll', false);
							$('#pol').multiselect('updateButtonText');
							$("#pol").multiselect('rebuild');

							$('#pod').multiselect('deselectAll', false);
							$('#pod').multiselect('updateButtonText');
							$("#pod").multiselect('rebuild');
						}, 2, false);
					}).error(function(data) {
					});

				}
			}
       });
        
        $scope.getMloByPort = function() {
            debugger;
            $http.get('app/freightmanifest/mlo?voyage='+$scope.freightManifest.voyageNo+'&polList='+$scope.freightManifest.polList+'&podList='+$scope.freightManifest.podList).success(function(datas) {
                $scope.mloList = datas;
                }).error(function(data) {
                });
        }
        
     /*   
        $scope.$watch('freightManifest.slotId', function(newValue, oldValue) {
            console.log("Port list");
            $scope.polList=[];
            if (newValue != '' && newValue != undefined) {
                console.log("Port list 222222");
            $http.get('app/freightmanifest/portList?voyageCode=' + $scope.freightManifest.voyageNo + '&sector=' + $scope.freightManifest.sectorId+'&slot='+$scope.freightManifest.slotId).success(function(data) {
                $scope.polList = data;
              
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
       });
        
        $scope.$watch('freightManifest.pol', function(newValue, oldValue) {
            console.log("set Pod");
            if (newValue != '' && newValue != undefined) {
                if($scope.podObj!=undefined){
                    $scope.freightManifest.pod=$scope.podObj.pod;         
                    }
            }
       });*/
        
     /*   $scope.getVoyage = function($item, $model, $label) {
            $http.post('app/freightmanifest/voyage', $item.vesselId).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
            });

        };*/
       /* $scope.getMlo = function($item, $model, $label) {
             $http.get('app/freightmanifest/mlo?voyage='+$item.voyageNo).success(function(datas) {
            $scope.mloList = datas;
            }).error(function(data) {
            });

        };*/

        /*$scope.getPort = function(voyage, sector,slot) {
            $http.get('app/freightmanifest/portList?voyageCode=' + voyage + '&sector=' + sector+'&slot='+slot).success(function(data) {
                $scope.polList = data;
              
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           
        };*/
        
        $scope.getPod = function(polObj) {
            console.log(polObj.pol);
            console.log(polObj.pod);
            $scope.freightManifest.pod=polObj.pod;
        
        };
        
        
        $scope.getDropdownvalue = function() {

                       
            $http.get('app/freightmanifest/vessel').success(function(datas) {
                console.log("vessel");
                console.log(datas);
                $scope.vesselList = datas;
            }).error(function(data) {
            });
            $http.get('app/freightmanifest/mlo?voyage='+$scope.freightManifest.voyageNo+'&polList='+$scope.freightManifest.pol+'&podList='+$scope.freightManifest.pod).success(function(datas) {
                $scope.mloList = datas;
                }).error(function(data) {
                });
            $http.get('app/freightmanifest/allPort').success(function(datas) {
                console.log("all port list");
                console.log(datas);
                $scope.polList= datas;   
                $scope.podList= datas;   
                $timeout(function() {
                    $('#pol').multiselect('deselectAll', false);
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                    
                    $('#pod').multiselect('deselectAll', false);
                    $('#pod').multiselect('updateButtonText');
                    $("#pod").multiselect('rebuild');
                }, 2, false);
            }).error(function(data) {
            });

            $http.get('app/freightmanifest/service').success(function(data) {
               // alert("Service");
                console.log("sector");
                console.log(data);
                $scope.sectorList = data;
          //      $scope.freightManifest.sectorId = data[0].sectorName;
            }).error(function(data) {
            });
            
            $http.get('app/freightmanifest/slot').success(function(datas) {
                $scope.slotList = datas;
            }).error(function(data) {
            });
            
            $http.get('app/freightmanifest/subSlot').success(function(datas) {
                $scope.subSlotList = datas;
            }).error(function(data) {
            });

        };
  //     $scope.getDropdownvalue();
       
       
       
       $scope.viewFreightManifestReport = function(freightManifestForm,freightManifest) {
debugger;
           $scope.freightManifest.sailingFromDate = $('#sailingFromDate').val();
           $scope.freightManifest.sailingToDate = $('#sailingToDate').val();
           $scope.freightManifest.voucherFromDate = $('#voucherFromDate').val();
           $scope.freightManifest.voucherToDate = $('#voucherToDate').val();
      
           var ifSel = false;
       if($scope.freightManifest.vesselId=='')
           {
               logger.logError("Please select Vessel!.");
           }else if($scope.freightManifest.voyageNo==''){
               logger.logError("Please select Voyage!.");
           }else{              
           if ($scope.freightManifest.vesselId == '' && $scope.freightManifest.voyageNo == '' && $scope.freightManifest.sectorId == '' && $scope.freightManifest.slotId == '' && $scope.freightManifest.subSlotCode == '' && $scope.freightManifest.polList == '' && $scope.freightManifest.podList == '' && $scope.freightManifest.mloId == '') {

            if (($scope.freightManifest.sailingFromDate == '' && $scope.freightManifest.sailingToDate == '') && ($scope.freightManifest.voucherFromDate == '' && $scope.freightManifest.voucherToDate == '')) {
                logger.logError("Please select any one search condition!.");
            } else {               
                      if($scope.freightManifest.sailingFromDate!='' && $scope.freightManifest.sailingToDate=='' ){
                           logger.logError("Please select Sailing to date!.");
                       }
                       else if($scope.freightManifest.sailingFromDate=='' && $scope.freightManifest.sailingToDate!=''){
                           logger.logError("Please select Sailing from date!.");
                       }    
                       else if($scope.freightManifest.voucherFromDate!='' && $scope.freightManifest.voucherToDate=='' ){
                           logger.logError("Please select Voucher to date!.");
                       }
                       else if($scope.freightManifest.voucherFromDate=='' && $scope.freightManifest.voucherToDate!='' ){
                           logger.logError("Please select Voucher from date!.");
                       }else {
                           ifSel=true;
                       }
                   }
               }else{
                   ifSel=true;
               }
           }
           if(ifSel){  
               console.log("Freight Manifest after");
               console.log($scope.freightManifest);
               $scope.freightManifest1={};
               angular.copy($scope.freightManifest,$scope.freightManifest1);
               if($scope.freightManifest.pol.indexOf("-")!=-1){
                   if($scope.freightManifest.pol!=null && $scope.freightManifest.pol!='' && $scope.freightManifest.pol!=undefined){
                   var polarr= ($scope.freightManifest.pol).split('-');
                   $scope.freightManifest1.pol        =  polarr[1] ;
               }
               }
               if($scope.freightManifest.pod.indexOf("-")!=-1){
                   if($scope.freightManifest.pod!=null && $scope.freightManifest.pod!='' && $scope.freightManifest.pod!=undefined){
                       var polarr= ($scope.freightManifest.pod).split('-');
                   $scope.freightManifest1.pod        =  polarr[1] ;
                   }
               }
               console.log("Freight Manifest after");
               console.log($scope.freightManifest1);

               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               
               
               $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
               setFreightManifestObj.setObj($scope.freightManifest1);
               $http.post('app/freightmanifest/viewReport',$scope.freightManifest1 ).success(function(data) {
                   console.log("data");
                   console.log(data);
                   if (data.success == true) {
                       console.log("Freight manifest data");
                       console.log(data);
                       sharedProperties.setObject(data)
                      // $rootScope.containerTypeList=data.containerList;
                       //console.log($rootScope.containerTypeList);
                       if(data.dynamicConList.length>0){
                           $location.path('/transaction/freightmanifest/view');
                       }else{
                           logger.logError("Record not found!"); 
                       }
                   } else {
                       if ($scope.dataLoopCount == 0) {
                           $scope.showEmptyLabel = true;
                       }
                       logger.logError("Error Please Try Again");
                   }
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
         }
       }
       
       $scope.isExportingData = false;
       $scope.exportExcel = function(){           
           $scope.freightManifest.sailingFromDate = $('#sailingFromDate').val();
           $scope.freightManifest.sailingToDate = $('#sailingToDate').val();
           $scope.freightManifest.voucherFromDate = $('#voucherFromDate').val();
           $scope.freightManifest.voucherToDate = $('#voucherToDate').val();
           var ifSel = false;
           if ($scope.freightManifest.vesselId == '' && $scope.freightManifest.voyageNo == '' && $scope.freightManifest.sectorId == '' && $scope.freightManifest.slotId == '' && $scope.freightManifest.subSlotCode == '' && $scope.freightManifest.polList == '' && $scope.freightManifest.podList == '' && $scope.freightManifest.mloId == '') {

            if (($scope.freightManifest.sailingFromDate == '' && $scope.freightManifest.sailingToDate == '') && ($scope.freightManifest.voucherFromDate == '' && $scope.freightManifest.voucherToDate == '')) {
                logger.logError("Please select any one search condition!.");
            } else {               
                      if($scope.freightManifest.sailingFromDate!='' && $scope.freightManifest.sailingToDate=='' ){
                           logger.logError("Please select Sailing to date!.");
                       }
                       else if($scope.freightManifest.sailingFromDate=='' && $scope.freightManifest.sailingToDate!=''){
                           logger.logError("Please select Sailing from date!.");
                       }    
                       else if($scope.freightManifest.voucherFromDate!='' && $scope.freightManifest.voucherToDate=='' ){
                           logger.logError("Please select Voucher to date!.");
                       }
                       else if($scope.freightManifest.voucherFromDate=='' && $scope.freightManifest.voucherToDate!='' ){
                           logger.logError("Please select Voucher from date!.");
                       }else {
                           ifSel=true;
                       }
                   }
               }else{
                   ifSel=true;
               }
           if(ifSel){  
               console.log("Freight Manifest after");
               console.log($scope.freightManifest);
               $scope.freightManifest1={};
               angular.copy($scope.freightManifest,$scope.freightManifest1);
               if($scope.freightManifest.pol.indexOf("-")!=-1){
                   if($scope.freightManifest.pol!=null && $scope.freightManifest.pol!='' && $scope.freightManifest.pol!=undefined){
                   var polarr= ($scope.freightManifest.pol).split('-');
                   $scope.freightManifest1.pol        =  polarr[1] ;
               }
               }
               if($scope.freightManifest.pod.indexOf("-")!=-1){
                   if($scope.freightManifest.pod!=null && $scope.freightManifest.pod!='' && $scope.freightManifest.pod!=undefined){
                       var polarr= ($scope.freightManifest.pod).split('-');
                   $scope.freightManifest1.pod        =  polarr[1] ;
                   }
               }
               console.log("Freight Manifest after");
               console.log($scope.freightManifest1);
               
               $scope.isExportingData = true;

               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();

			   // Get voyage number safely
			   var voyageNo = "_" + ($scope.freightManifest1.voyageNo || "").replace(/[\\\/:*?"<>|]/g, "_");

			   // Build filename
			   $scope.filename = "FreightManifest" + voyageNo + "_" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";
			   $scope.freightManifest1.filename = "FreightManifest" + voyageNo + "_" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

//               $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
//               $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;

			   setFreightManifestObj.setObj($scope.freightManifest1);

               $http.post('app/freightmanifest/excelexport',$scope.freightManifest1).success(function(data) {
                   if (data.success == true) {
                       if(data.dynamicConList1.length>0){
                           
                           $('#exportXl').remove();
                           $('.excel').append('<div id="exportXl"></div>');
                                   var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                               
                                  $('#exportXl').append(file);
                                  $("#tbExcelExport").bind('click', function() {
                                  });
                                  $('#tbExcelExport').simulateClick('click');
                           
                           
                        /*   $("#freightManifestExcelLink").bind('click', function() {
                           });
                           $('#freightManifestExcelLink').simulateClick('click');
                        */   logger.logSuccess("Exported successfully!");
                       }
                       else{
                           logger.logError("Record not found!"); 
                       }
                   }else{
                       logger.logError("Failed to Export!..");
                   }
                  $scope.isExportingData = false; 
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
                   $scope.isExportingData = false;
               });
           }
       
   };
   
   //temp
   $scope.exportExcelRights = function(){           
           $scope.freightManifest.sailingFromDate = $('#sailingFromDate').val();
           $scope.freightManifest.sailingToDate = $('#sailingToDate').val();
           $scope.freightManifest.voucherFromDate = $('#voucherFromDate').val();
           $scope.freightManifest.voucherToDate = $('#voucherToDate').val();
           var ifSel = false;
           if ($scope.freightManifest.vesselId == '' && $scope.freightManifest.voyageNo == '' && $scope.freightManifest.sectorId == '' && $scope.freightManifest.slotId == '' && $scope.freightManifest.subSlotCode == '' && $scope.freightManifest.polList == '' && $scope.freightManifest.podList == '' && $scope.freightManifest.mloId == '') {

            if (($scope.freightManifest.sailingFromDate == '' && $scope.freightManifest.sailingToDate == '') && ($scope.freightManifest.voucherFromDate == '' && $scope.freightManifest.voucherToDate == '')) {
                logger.logError("Please select any one search condition!.");
            } else {               
                      if($scope.freightManifest.sailingFromDate!='' && $scope.freightManifest.sailingToDate=='' ){
                           logger.logError("Please select Sailing to date!.");
                       }
                       else if($scope.freightManifest.sailingFromDate=='' && $scope.freightManifest.sailingToDate!=''){
                           logger.logError("Please select Sailing from date!.");
                       }    
                       else if($scope.freightManifest.voucherFromDate!='' && $scope.freightManifest.voucherToDate=='' ){
                           logger.logError("Please select Voucher to date!.");
                       }
                       else if($scope.freightManifest.voucherFromDate=='' && $scope.freightManifest.voucherToDate!='' ){
                           logger.logError("Please select Voucher from date!.");
                       }else {
                           ifSel=true;
                       }
                   }
               }else{
                   ifSel=true;
               }
           if(ifSel){  
               console.log("Freight Manifest after");
               console.log($scope.freightManifest);
               $scope.freightManifest1={};
               angular.copy($scope.freightManifest,$scope.freightManifest1);
               if($scope.freightManifest.pol.indexOf("-")!=-1){
                   if($scope.freightManifest.pol!=null && $scope.freightManifest.pol!='' && $scope.freightManifest.pol!=undefined){
                   var polarr= ($scope.freightManifest.pol).split('-');
                   $scope.freightManifest1.pol        =  polarr[1] ;
               }
               }
               if($scope.freightManifest.pod.indexOf("-")!=-1){
                   if($scope.freightManifest.pod!=null && $scope.freightManifest.pod!='' && $scope.freightManifest.pod!=undefined){
                       var polarr= ($scope.freightManifest.pod).split('-');
                   $scope.freightManifest1.pod        =  polarr[1] ;
                   }
               }
               console.log("Freight Manifest after");
               console.log($scope.freightManifest1);

               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               
               
               $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
               setFreightManifestObj.setObj($scope.freightManifest1);
               
               
    
               $http.post('app/freightmanifest/excelexportRights',$scope.freightManifest1).success(function(data) {
                   if (data.success == true) {
                       if(data.dynamicConList1.length>0){
                           
                           $('#exportXl').remove();
                           $('.excel').append('<div id="exportXl"></div>');
                                   var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                               
                                  $('#exportXl').append(file);
                                  $("#tbExcelExport").bind('click', function() {
                                  });
                                  $('#tbExcelExport').simulateClick('click');
                           
                           
                        /*   $("#freightManifestExcelLink").bind('click', function() {
                           });
                           $('#freightManifestExcelLink').simulateClick('click');
                        */   logger.logSuccess("Exported successfully!");
                       }
                       else{
                           logger.logError("Record not found!"); 
                       }
                   }else{
                       logger.logError("Failed to Export!..");
                   }
                   
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           }
       
   };
       
       $scope.isCustomerWiseExporting = false;
   	   $scope.excelExportCustomerWise = function(){           
       $scope.freightManifest.sailingFromDate = $('#sailingFromDate').val();
       $scope.freightManifest.sailingToDate = $('#sailingToDate').val();
       $scope.freightManifest.voucherFromDate = $('#voucherFromDate').val();
       $scope.freightManifest.voucherToDate = $('#voucherToDate').val();
       
       /*if($scope.freightManifest.sailingFromDate==null || $scope.freightManifest.sailingFromDate==''){
           logger.logError("Please select Sailing from date!.");
       }else if($scope.freightManifest.sailingToDate==null || $scope.freightManifest.sailingToDate==''){
           logger.logError("Please select Sailing to date!.");
       }*/
       var ifSel=false;
       if($scope.freightManifest.vesselId=='' && $scope.freightManifest.voyageNo=='' && $scope.freightManifest.sectorId=='' 
           && $scope.freightManifest.slotId=='' && $scope.freightManifest.subSlotCode == '' && $scope.freightManifest.polList=='' && $scope.freightManifest.podList=='' 
           && $scope.freightManifest.mloId=='')
           {
           
               if(($scope.freightManifest.sailingFromDate=='' && $scope.freightManifest.sailingToDate=='') && ($scope.freightManifest.voucherFromDate=='' && $scope.freightManifest.voucherToDate=='')){
                   logger.logError("Please select any one search condition!.");
               }
               else{               
               
                   if($scope.freightManifest.sailingFromDate!='' && $scope.freightManifest.sailingToDate=='' ){
                       logger.logError("Please select Sailing to date!.");
                       
                   }
                   else if($scope.freightManifest.sailingFromDate=='' && $scope.freightManifest.sailingToDate!=''){
                       logger.logError("Please select Sailing from date!.");
                       
                   }    
                   else   if($scope.freightManifest.voucherFromDate!='' && $scope.freightManifest.voucherToDate=='' ){
                       logger.logError("Please select Voucher to date!.");
                           
                       }
                       else if($scope.freightManifest.voucherFromDate=='' && $scope.freightManifest.voucherToDate!='' ){
                           logger.logError("Please select Voucher from date!.");
                          
                       }else {
                           ifSel=true;
                       }
                 
               }
              
           
               
           }else{
               ifSel=true;
           }
       if(ifSel){

           console.log("Freight Manifest after");
           console.log($scope.freightManifest);
           $scope.freightManifest1={};
           angular.copy($scope.freightManifest,$scope.freightManifest1);
           if($scope.freightManifest.pol.indexOf("-")!=-1){
               if($scope.freightManifest.pol!=null && $scope.freightManifest.pol!='' && $scope.freightManifest.pol!=undefined){
               var polarr= ($scope.freightManifest.pol).split('-');
               $scope.freightManifest1.pol        =  polarr[1] ;
           }
           }
           if($scope.freightManifest.pod.indexOf("-")!=-1){
               if($scope.freightManifest.pod!=null && $scope.freightManifest.pod!='' && $scope.freightManifest.pod!=undefined){
                   var polarr= ($scope.freightManifest.pod).split('-');
               $scope.freightManifest1.pod        =  polarr[1] ;
               }
           }
           console.log("Freight Manifest after");
           console.log($scope.freightManifest1);
           
           $scope.isCustomerWiseExporting = true;
           var d = new Date();
           var n = d.getMinutes();
           var s = d.getSeconds();
           var mon=Number(d.getMonth())+1;
           var day=d.getDate();
           var yr=d.getFullYear();
           var ms=d.getMilliseconds();
           
           
           // Get voyage number safely
			var voyageNo = "_"+($scope.freightManifest1.voyageNo || "").replace(/[\\\/:*?"<>|]/g, "_");
 
			// Build filename
			$scope.filename = "FreightManifest-CustomerWise" + voyageNo + "_" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";
			$scope.freightManifest1.filename = "FreightManifest-CustomerWise" + voyageNo + "_" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;
           
//           $scope.filename="FreightManifest-CustomerWise"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
//           $scope.freightManifest1.filename="FreightManifest-CustomerWise"+day+""+mon+""+yr+""+n+""+s+""+ms;
           
           setFreightManifestObj.setObj($scope.freightManifest1);
       
    
           $http.post('app/freightmanifest/excelExportCustomerWise',$scope.freightManifest1).success(function(data) {
               if (data.success == true) {
                   if(data.dynamicConList.length>0){
                       $('#exportXl').remove();
                       $('.excel').append('<div id="exportXl"></div>');
                               var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                           
                              $('#exportXl').append(file);
                              $("#tbExcelExport").bind('click', function() {
                              });
                              $('#tbExcelExport').simulateClick('click');
                       
                       logger.logSuccess("Exported successfully!");
                   }
                   else{
                       logger.logError("Record not found!"); 
                   }
               }else{
                   logger.logError("Failed to Export!..");
               }
            $scope.isCustomerWiseExporting = false;   
           }).error(function(data) {
               logger.logError("Error Please Try Again");
               $scope.isCustomerWiseExporting = false;
           });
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
   };
   
    });
     
     app.service('setFreightManifestObj', function() {
       var freightManifestObj ={};
       this.setObj = function(obj) {
           freightManifestObj=obj;
         }
       
       this.getObj = function() {
         return freightManifestObj;
       }
      });
   
     
      app.controller('freightManifestReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
              $modal, utilsService,$filter,sharedProperties,$window,$controller,$state, setFreightManifestObj,$stateParams) {
        $scope.containerTypeList =[];
        $scope.containerQtyList =[];
        $scope.loadingList =[];
        $scope.vesselCode="";
        $scope.vesselName="";
        $scope.voyage="";
        debugger;
        $scope.totContainerHdr=["20's","40's","Total Teus"];
        var freightManifest=sharedProperties.getObject()
        
        $scope.containerTypeList = freightManifest.containerList;
        $scope.containerQtyList =freightManifest.dynamicConList;
        $scope.loadingList =freightManifest.loadingList;
        $scope.listSize2 =freightManifest.listSize2;$stateParams
        $scope.portList =freightManifest.portList;
        
        var freightManifestHdrObj=setFreightManifestObj.getObj();
        
        $scope.vesselCode=freightManifestHdrObj.vesselId;
        $scope.vesselName=freightManifestHdrObj.vesselName;
        $scope.voyage=freightManifestHdrObj.voyageNo;
        $scope.sectorId=freightManifestHdrObj.sectorId;
        $scope.generalInvAmount=freightManifest.generalInvAmount;
        
        console.log("portlist list");
        console.log(freightManifest);
        
        $scope.totalArray=[];
        $scope.calculateGrantTot = function(slottotal){
           if($scope.totalArray.length>0){
            for(var i=0;i<$scope.totalArray.length;i++){
                
                if(!isNaN(parseInt(slottotal[i]))){
                    if(isNaN(parseInt($scope.totalArray[i]))){
                        $scope.totalArray[i]=0+parseInt(slottotal[i]);
                    }else{
                        $scope.totalArray[i]=parseInt($scope.totalArray[i])+parseInt(slottotal[i]);
                    }
                
                }
            }
        }else{
            $scope.totalArray=angular.copy(slottotal)
        }
       console.log("totalArray");
       console.log($scope.totalArray);
        }
        
        console.log("service object ");
        debugger;
        console.log(setFreightManifestObj.getObj());
        $scope.exportExcel = function(){           
         

     $scope.freightManifest1=setFreightManifestObj.getObj();

                $http.post('app/freightmanifest/excelexport',setFreightManifestObj.getObj()).success(function(data) {
                    if (data.success == true) {
                       /* $("#freightManifestExcelLink").bind('click', function() {
                        });
                        $('#freightManifestExcelLink').simulateClick('click');*/
                        $scope.filename=  $scope.freightManifest1.filename+".xlsx";
                        $('#exportXl').remove();
                        $('.excel').append('<div id="exportXl"></div>');
                                var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                            
                               $('#exportXl').append(file);
                               $("#tbExcelExport").bind('click', function() {
                               });
                               $('#tbExcelExport').simulateClick('click');
                               
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to Export!..");
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
           
            
        };
        
      
        
       
        $scope.cancel = function() {
            $location.path("/transaction/freightmanifest/search");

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
        };
        
        $scope.cancelng = function() {
            console.log("Cnacel");
            ngDialog.close();
        }
        
      /*   $scope.printInvoice = function(invoiceNo){
            if(invoiceNo !='-'){
                var url="#/invoice/singleInvoiceFmView/"+invoiceNo;
                var mywindow = $window.open(url, 'Simatech', 'height=500,width=1500,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            }
        } 
        
          $scope.printQuote = function(quotationNO){
            if(quotationNO !='-'){
                var url="#/quotation/FmQuoteview/"+quotationNO;
                var mywindow = $window.open(url, 'Simatech', 'height=500,width=1500,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            }
        }*/
         
         $scope.printQuote = function(quotation) {
             if(quotation!=null && quotation!='' && quotation != '-' && quotation!=undefined){
             $scope.quotation=quotation;
             var quotType=quotation.substring(0, 2);
             if(quotType=='QO'){
                 ngDialog.open({
                     scope : $scope,
                     template : 'views/salesmarketing/pricing/quotation/FreightManifestquotationView',
                     controller : $controller('fmQuotationViewCtrl', {
                         quotation : quotation,
                         $stateParams :$stateParams,
                         $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                         logger:logger, utilsService:utilsService, $state:$state, $window:$window
                     }),
                     className : 'ngdialog-theme-plain',
                     showClose : false,
                     closeByDocument : false,
                     closeByEscape : false,
                     preCloseCallback : $scope.getList
                 });
                 }
             if(quotType=='QT'){
                 ngDialog.open({
                     scope : $scope,
                     template : 'views/salesmarketing/pricing/quotation/FreightManifestTransQuotationView',
                     controller : $controller('TransQuotViewCtrl', {
                         quotation : quotation,
                         $stateParams :$stateParams,
                         $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                         logger:logger, utilsService:utilsService, $state:$state, $window:$window
                     }),
                     className : 'ngdialog-theme-plain',
                     showClose : false,
                     closeByDocument : false,
                     closeByEscape : false,
                     preCloseCallback : $scope.getList
                 });
                }
             
             }
         }
         
         $scope.printInvoice = function(invoiceNo) {
             if(invoiceNo != '-'){
             $scope.invoiceNo=invoiceNo;
             ngDialog.open({
                 scope : $scope,
                 template : 'views/finance/invoice/freightManifestInvoiceView',
                 controller : $controller('fmInvoiceViewController', {
                     invoiceNo : invoiceNo,
                     $stateParams :$stateParams,
                     $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                     logger:logger, utilsService:utilsService, $state:$state, $window:$window
                 }),
                 className : 'ngdialog-theme-plain',
                 showClose : false,
                 closeByDocument : false,
                 closeByEscape : false,
                 preCloseCallback : $scope.getList
             });
             } 
         }
      
    });
      
 app.controller('fmInvoiceViewController', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
              $modal, utilsService,$filter,sharedProperties,$window,$controller,$state, setFreightManifestObj,$stateParams) {
          $scope.viewInvoiceHeaderDtl = [ {
              slNo : '',
              accountHead : '',
              amountaed : '',
              amountusd : '',
          } ];
      debugger;
          var invoiceNo = $scope.invoiceNo;
      debugger;
          $http.get('app/invoice/singleInvoiceViewNew?invoiceNo=' + invoiceNo).success(function(data) {
              console.log(data);
              if (data.errors.length == 0) {
                  $scope.viewInvoiceHeader = data.invoice;
                  $scope.viewInvoiceHeaderDtl = data.searchList;
                  $scope.viewInvoiceHeaderDtl[0].slNo = 0;
                  angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
                      console.log("HI = " + index);
                      $scope.viewInvoiceHeaderDtl[index].slNo = index + 1;
                  });

              } else {
                  logger.logError("Error Please Try Again");
              }
          });
          $scope.close = function() {
              ngDialog.close();     
          };
});
 
 app.controller('fmQuotationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
     debugger;
     var quotation = $scope.quotation;
     $scope.lQuotationobj = [];
     $http.post('app/Quotation/getQuotationDetails', quotation).success(function(data) {
         console.log(data);
         $scope.lQuotationobj = data.lQuotationBean;
     }).error(function(data) {
         logger.logError("Error Please Try Again");
     });
     
     $scope.close = function() {
         ngDialog.close();     
     };
 });
 
 app.controller('TransQuotViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter,utilsService,$stateParams) {
     var quotation=$scope.quotation;
     console.log(quotation);
     $scope.lTransQuotobj=[];
     $http.post('app/TransQuotSel/getQuotationDetails',
             quotation).success(function(data) {
                  console.log(data);
                     $scope.lTransQuotobj=data.lTransQuotBean;
               }).error(function(data) { 
                   logger.logError("Error Please Try Again");
               });
     
     $scope.close = function() {
         ngDialog.close();     
     };
     /*   $scope.print = function() {
             var url = 'app/TransQuotSel/print?quotationNo=' + quotation;
             var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
             wnd.print();
         }
        
     $scope.cancel = function() {
         $location.path("/transhQuotList/list" ).search({'quotationNo': $stateParams.quotation});

     };
     
   
     
     $scope.saveas=function(){
         $location.path("/transhQuotList/copy/"+quotation);
     }*/

 });

    
      app.filter('sumByKey', function () {
     //   alert("filer");
        return function (data, key) {    
            if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                return 0;
            }
          
            var sum = 0;
            for (var i = data.length - 1; i >= 0; i--) {
                if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                sum += parseInt(data[i][key]);
                }
            }          
            return sum;
        };
    });
    
      app.filter('sumByKeyAmount', function () {
          //   alert("filer");
             return function (data, key) {    
                 if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                     return 0;
                 }
               
                 var sum = 0;
                 for (var i = data.length - 1; i >= 0; i--) {
                     if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                     sum += parseFloat(data[i][key]);
                     }
                 }   
                 sum=(sum>0)?sum.toFixed(2):0;
                 return sum;
             };
         });
      
      app.filter('generalInvoiceTot', function () {
          //   alert("filer");
             return function (data, key,giamt) {    
                 if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                     return 0;
                 }
               console.log(giamt);
                 var sum = 0;
                 for (var i = data.length - 1; i >= 0; i--) {
                     if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                     sum += parseFloat(data[i][key]);
                     }
                 }   
                 sum=(sum>0)?sum.toFixed(2):0;
                 sum=parseFloat(sum)+parseFloat(giamt);
                 return sum;
             };
         });
      
      app.filter('sumBySTKeyAmount', function () {
          //   alert("filer");
             return function (data, key,polId,podId) {    
                 if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                     return 0;
                 }
               
                 var sum = 0;
                 for (var i = data.length - 1; i >= 0; i--) {
                     
                     if(data[i]['polId']==polId && data[i]['podId']==podId)
                        
                         if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                             //console.log("sum==="+data[i][key]+"="+(data[i][key]).length);
                             sum += parseFloat(data[i][key]);
                         }
                 }   
                 sum=(sum>0)?sum.toFixed(2):0;
                 return sum;
             };
         });
      
      app.filter('sumBySTKey', function () {
     //   alert("filer");
        return function (data, key,polId,podId) {    
            if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
                return 0;
            }
          
            var sum = 0;
            for (var i = data.length - 1; i >= 0; i--) {
                
                if(data[i]['polId']==polId && data[i]['podId']==podId)
                   
                    if(data[i][key]!=null && data[i][key]!="" && data[i][key]!=undefined && data[i][key]!='NaN' && data[i][key]!="-"){
                        //console.log("sum==="+data[i][key]+"="+(data[i][key]).length);
                        sum += parseInt(data[i][key]);
                    }
            }          
            return sum;
        };
    });
    
      app.filter('sumByArr', function () {
      //  alert("filer");
        return function (data,indx,indx1,polId,podId) {           
            if (typeof (data) === 'undefined') {
                return 0;
            }
        
            var sum = 0;           
            for (var i = 0; i <=indx1; i++) {
                if(data[i].polId==polId && data[i].podId==podId)
                sum = sum + parseInt(data[i].quantityList[indx]);
            }
                  
            return sum;
        };
    });
      app.filter('sumByGTArr', function () {
     //   alert("filer");
        return function (data,indx) {           
            if (typeof (data) === 'undefined') {
                return 0;
            }
           var sum = 0;           
            for (var i = 0; i < data.length; i++) {
             //   console.log("grand total="+data[i].quantityList[indx]);
                sum = sum + parseInt(data[i].quantityList[indx]);
            }
                  
            return sum;
        };
        
        
    });
      app.filter('sumByGTArr1', function () {
          //   alert("filer");
           return function (data,indx) {    
               console.log(indx);
              /*   if (typeof (data) === 'undefined') {
                     return 0;
                 }
                var sum = 0;       
                console.log(data);
                for (var j = 0; j < data.length; j++) {
                var slotTot=data[j].slotTotal;
             //   console.log(j+"=="+indx);
                 for (var i = 0; i < slotTot.length; i++) {
                //     console.log("grand total="+slotTot[indx]);
                     sum = sum +parseInt(slotTot[indx]);
                 }
                }*/
                   var sum=0;    
                 return sum;
             };
  });

