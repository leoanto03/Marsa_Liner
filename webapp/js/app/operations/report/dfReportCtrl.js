'use strict';
app.controller('dfReportCtrl', function(sharedProperties,$scope, $rootScope, $http, $location,$state, logger, $log, ngDialog, $modal, utilsService, $window,$filter,$timeout){
    $scope.vesselList = [];
    $scope.sectorList = [];
    $scope.slotList =[];
    $scope.polList = [];
    $scope.podList = [];
    $scope.potList = [];
    $scope.validated = false;
    $scope.itemsByPage = 150;
    $scope.summaryReportList = [];
    $scope.messageHeaderList =  [];
    $scope.grandReportList = []; 
    $scope.slotheader=[];
    $scope.slotReportList=[];
    
    $scope.transhipmentSummary = {
        polWithSeq:'',
        fpod:'',
        slot :'',
        slotshortName:'',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        mloshtname :[],
        poll : [],
        podl : [],
        fpd : [],
    }; 
    $scope.totContainerHdr=["20's","40's","Total Teus"];
    $scope.selectall = true;
    $scope.selectAll = function(value){
        for(var index in $scope.messageHeaderList){
            console.log($scope.messageHeaderList[index])
            var colum = $scope.messageHeaderList[index];
            if(colum.isDefault == false){
                if(value == true){
                    colum.visible = true;
                }else{
                    colum.visible = false;
                }
            }
        }
            
    }
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
    $("#pol").multiselect({
        maxHeight: 200,
        width: 412,
        includeSelectAllOption: true,
        disableIfEmpty: true,
      });
    
    $("#pod").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
      });
    $(".multiselect").addClass("width_100 input-sm line-height-5");
    
    $scope.getDropdownvalue = function() {

        $http.get('booking/summary/slot').success(function(datas) {
            $scope.slotList = datas.slotList;     
        });
        
        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;     
        });
        
        $http.get('app/loadingSummary/dropDownList').success(function(datas) {
            $scope.subslotList = datas.subslotList;     
        });
        
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            $scope.cleardata('mloshortname_id');
            $scope.generateSel('mloshortname_id');
        }).error(function(data) {
        });
        
        $http.get('transhipment/summary/getPot').success(function(datas) {
            angular.forEach(datas.potList, function(value, key) {
                $scope.potList.push(value.id);
            });
            $timeout(function() {
                $('#fpod_id').multiselect('deselectAll', false);
                $('#fpod_id').multiselect('updateButtonText');
                $("#fpod_id").multiselect('rebuild');
            }, 2, false);
            $scope.generateSel('fpod_id');
       });
        $scope.bookingHeaderList=[];
        
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
      
        });
        $http.get('transhipment/summary/vesselCycle?formCode='+$('#form_code_id').val()).success(function(data) {
           // $scope.vesselList = data.vesselList;   
            $scope.messageHeaderList =  data.polPodSummaryHeaderList;
            $scope.bookingHeaderList =  data.bookingSummaryHeaderList;
            
        });
    };
    $scope.getDropdownvalue();   
    
    $scope.$watch('transhipmentSummary.vesselName', function(newValue, oldValue) {
        $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
            $scope.voyageList = data;
         });
    });
    
    $scope.$watch('transhipmentSummary.voyageNo', function(newValue, oldValue) {
        $scope.transhipmentSummary.sectorId = '';
        $scope.sectorList = [];
        $scope.portList = [];
        if(newValue != ''){
            $scope.onChangeVoyage($scope.transhipmentSummary.voyageNo);
//            $scope.FetchPort($scope.transhipmentSummary.voyageNo);
        }
    });
      $scope.onChangeVoyage = function(voyageNo) {
        $http.post('transhipment/summary/service', voyageNo).success(function(data) {
             $scope.sectorList = data;
             $scope.transhipmentSummary.sectorId = data[0].sectorName;
             $scope.FetchPort(voyageNo);
           }).error(function(data) {
           });
         };
         
         //Get Pol dropDown 
         $scope.FetchPort = function(voyageNo) {
             $http.post('booking/summary/pol', voyageNo).success(function(data) {                
//                 $scope.polList = data.polList;
                 $scope.polList = [];
                 
                 angular.forEach(data.polList, function(value, key) {
                     $scope.polList.push(value.id);
                 });
                 $timeout(function() {
                     $('#pol').multiselect('deselectAll', false);
                     $('#pol').multiselect('updateButtonText');
                     $("#pol").multiselect('rebuild');
                 }, 2, false);
                 
                 $timeout(function() {
                     $('#pod').multiselect('deselectAll', false);
                     $('#pod').multiselect('updateButtonText');
                     $("#pod").multiselect('rebuild');
                 }, 2, false);
             });
             
         }
       
         $scope.findbooking=function(transId,bookdtlid){
             
             $http.get('transhipment/summary/bookingsummaryCycle?transId=' + transId + '&bookdtlid=' + bookdtlid + '').success(function(data) {
                 
                     $scope.lBookingSummary = data.lBookingSummary; 
                     
                     ngDialog.open({
                         template : 'bookingsummary',
                         scope : $scope
                     });
                 
                
             });
         }
         
         $scope.closeDialog = function() {
             
            
             ngDialog.close();
             
         };
      
      /* $scope.gettranshipmentSummaryReport = function(transhipmentSummaryForm,transhipmentSummary) {
       $http.post('transhipment/summary/getCycleReport',$scope.transhipmentSummary ).success(function(data) {
           
           
           console.log(" trans data");
           console.log(data);
       //  $location.path('salesmarketing/booking/transhipmentSummaryView');
          if (data.success == true) {
              $scope.summaryReportList = data.lTranshipmentSummary;
              $scope.grandReportList = data.grandReportList; 
              $scope.slotheader=$scope.grandReportList.slotSet;
              $scope.slotReportList=$scope.grandReportList.resultList;
           } else {
               
               $scope.summaryReportList = [];
               $scope.grandReportList = []; 
               $scope.slotheader=[];
               $scope.slotReportList=[];
               if ($scope.dataLoopCount == 0) {
                   $scope.showEmptyLabel = true;
               }
               logger.logError("Error Please Try Again");
           }
        }).error(function(data) {
           logger.logError("Error Please Try Again");
        });
       };*/
       
       $scope.selectedVisibility = [];
       $scope.getSelectedColumn=function(index){
           
           var value = $scope.messageHeaderList.indexOf(index);
           var indexExsists = $scope.selectedVisibility.indexOf(index);
           if(indexExsists ==-1)
               {
                   $scope.selectedVisibility.push(value);
               }
       };
       
       $scope.onDropComplete = function (index, obj, evt) {
           var otherIndex = $scope.messageHeaderList.indexOf(obj);
           
           if(index !=undefined){
               $scope.messageHeaderList.splice(otherIndex, 1);
               $scope.messageHeaderList.splice(index, 0, obj);
           }

           else if(index = "undefined"){
               $scope.messageHeaderList.splice(otherIndex, 1);
               $scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
           }
       };
       
       $scope.resetTranshipmentSummary = function(){
           $scope.transhipmentSummary = {
                   polWithSeq:'',
                   fpod:'',
                   pot1 : '',
                   pot2 :'',
                   pot3 : '',
                   pot4 :'',
                   slot :'',
                   slotshortName:'',
                   vesselName : '',
                   voyageNo : '',
                   sectorId : '',
                   sectorName : ''
               }; 
           $scope.summaryReportList = [];
           $scope.grandReportList = []; 
           $scope.slotheader=[];
           $scope.slotReportList=[];
       };
       
       
       $scope.getDFReportList = function(){
           $scope.rowCollection = [];
           $scope.displayedCollection = [];
           $http.post('transhipment/summary/getDFReport', $scope.transhipmentSummary).success(function(data) {
               console.log(data);
               if (data.success == true) {
                   $scope.rowCollection = $scope.rowCollection.concat(data.dfReportList);
                   if(data.dfReportList.length==0){
                       logger.logError("No Records Found!...");
                   }
               }else{
                   logger.logError("Some errors occured.Please try again!...");
               }
               
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
           
       }
       
       
       
       
       //excel export 
       $scope.exportExcel = function(){
          /* debugger;
           $scope.generalLedger.fromDate = $('#fromDate').val();
           $scope.generalLedger.toDate = $('#toDate').val();
           if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){*/
               $http.post('transhipment/summary/exportDfReport', $scope.transhipmentSummary).success(function(data) {
                   if(data){
                       debugger;
                       $("#GLExport1").bind('click', function() {
                       });
                       $('#GLExport1').simulateClick('click');
                       logger.logSuccess("Exported successfully!");
                   }else{
                       logger.logError("Failed to export");
                   }
                   
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           /*}else{
               if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                   logger.logError("Please select Company and valid date range");
               else if($scope.generalLedger.companyCode =='')
                   logger.logError("Please select Company");
               else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                   logger.logError("Please select valid date range");
           }*/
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

//for every port total calculated
app.filter('sumByST', function () {
    return function (data, key,pol,fpod) {    
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }
      
        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            if(data[i]['pol']==pol && data[i]['fpod']==fpod)
            sum += parseInt(data[i][key]);
        }          
        return sum;
    };
});

//grand total
app.filter('sumGrand', function () {
    return function (data, key) {    
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }
        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += parseInt(data[i][key]);
        }          
        return sum;
        
    };
  
});


app.filter('sumGrandtotal', function () {
  return function (data, key ,sum20) {  
      if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
          return 0;
      }    
      var sum = 0;
     for (var i = data.length - 1; i >= 0; i--) {
          sum += parseInt(data[i][key][sum20]);   
          
      }         
      return sum;
  };

});

//For Sub Total

app.filter('sumSubTot', function () {
   
    return function (data, key, key1,POL) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }
        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            if(data[i]['POL'] == POL)
            sum += parseInt(data[i][key][key1]);
        } 
        return sum;
    };
});


