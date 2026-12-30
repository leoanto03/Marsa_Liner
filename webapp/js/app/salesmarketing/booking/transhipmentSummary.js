'use strict';
app.controller('transhipmentsummarySearchCtrl', function(sharedProperties,$scope, $rootScope, $http, $location,$state, logger, $log, ngDialog, $modal, utilsService, $window,$filter){
    $scope.vesselList = [];
    $scope.sectorList = [];
    $scope.slotList =[];
    $scope.polList = [];
    $scope.podList = [];
    $scope.potList = [];
    $scope.validated = false;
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
        sectorName : ''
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
    $scope.getDropdownvalue = function() {

        $http.get('booking/summary/slot').success(function(datas) {
            $scope.slotList = datas.slotList;     
        });
        
        $http.get('transhipment/summary/getPot').success(function(datas) {
            $scope.potList =datas.potList; 
       });
        $scope.bookingHeaderList=[];
        
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
      
        });
        $http.get('transhipment/summary/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
           // $scope.vesselList = data.vesselList;   
            $scope.messageHeaderList =  data.polPodSummaryHeaderList;
            $scope.bookingHeaderList =  data.bookingSummaryHeaderList;
            
        });
    };
    $scope.$watch('transhipmentSummary.vesselName', function(newValue, oldValue) {
        $scope.transhipmentSummary.voyageNo = '';
        $scope.transhipmentSummary.sectorId = '';
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.transhipmentSummary.vesselName);
        }
    });
   

    $scope.getDropdownvalue();   
    
    $scope.onChangeVessel = function(vesselName) {
        console.log(vesselName);
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselName).success(function(data) {
        
           $scope.voyageList = data;
        });
    };  
    
    $scope.$watch('transhipmentSummary.voyageNo', function(newValue, oldValue) {
        $scope.transhipmentSummary.sectorId = '';
        $scope.sectorList = [];
        $scope.portList = [];
        if(newValue != ''){
            $scope.onChangeVoyage($scope.transhipmentSummary.voyageNo);
            $scope.FetchPort($scope.transhipmentSummary.voyageNo);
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
                 $scope.polList = data.polList;
             });
             
         }
       
         $scope.findbooking=function(transId,bookdtlid){
             
             $http.get('transhipment/summary/bookingsummary?transId=' + transId + '&bookdtlid=' + bookdtlid + '').success(function(data) {
                 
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
      
       $scope.gettranshipmentSummaryReport = function(transhipmentSummaryForm,transhipmentSummary) {
       $http.post('transhipment/summary/getReport',$scope.transhipmentSummary ).success(function(data) {
           
           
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
       };
       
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
       
       //excel export 
       $scope.excel=function(transhipmentSummary,summaryReportList,messageHeaderList){    
  
           var groupHeaderSelectedList= $filter('filter')($scope.messageHeaderList, { visible: true}, true);
           var objWholeData = {
                     'headerDetails' :  $scope.transhipmentSummary   ,
                    'lTranshipmentSummary'  : summaryReportList,
                     'slotSet'         : $scope.slotheader,
                     'resultList'  : $scope.slotReportList,
                      'polPodSummaryHeaderList': groupHeaderSelectedList,
               };  
           
           console.log("whole data");
           console.log(objWholeData);

     $http.post("transhipment/summary/generateExcel",objWholeData).success(function(response) {
           
              $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/TranshipmentSummary.xlsx" download="TranshipmentSummary.xlsx"></a>');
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

