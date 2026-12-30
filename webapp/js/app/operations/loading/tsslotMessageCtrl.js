'use strict';
app.directive('item', function($compile) {
    function createTDElement(directive,visible) {
      var table = angular.element('<table><tr><td ' + directive + ' '
      +'ng-class="{show:'+visible+',hide:'+!visible+'}"></td></tr></table>');
      return table.find('td');
    }

    function render(element, scope) {
      var column, html, i;
      for (i = 0; i < scope.columns.length; i++) {
          column = scope.columns[i];
          scope.column = column;
          html = $compile(createTDElement(column.directive,column.visible))(scope);
          element.append(html);
      }
    }

    return {
      restrict: 'A',
      scope: {
        item: "=",
        columns: "="
      },
      transclude: true,
      controller: function($scope, $element,$timeout) {
        $scope.$watch(function()  {
          return $scope.columns;
        },
        function(newvalue, oldvalue) {
          if (newvalue !== oldvalue) {
              
                  $element.children().remove();
            $timeout(function(){  
                  render($element, $scope);
            },10);
         }
        },true);
      },
      compile: function() {
        return function(scope, element) {
          render(element, scope);
        };

      }
    };

  });

  app.directive("column", function($compile) {
      
     var getTemplate = function(contentType) {
        var   template = contentType;
        return template;
      };
     var getType = function(scope,ele,type){
         var html = ' <label class="i-checks m-b-none"><input type='+type+' ng-model= item.'+scope.$parent.column.id+'><i></i></label>';
         return html;
     } 
     var linker = function(scope, element, attrs) {
          var value = scope.$parent.item[scope.$parent.column.id];
          var type =  scope.$parent.column.columnType;
          if(value != "" && value != null){
              element.html(getTemplate(value));
          }
          else if(type !=undefined){
              element.html(getType(scope, element,type));
            }
          $compile(element.contents())(scope);
      };
    return {
      restrict: 'A',
      link: linker,
      scope: {
              content:'='
      }
    };
  });
  
  app.service("reportHeaderService",function($http,$q){
      
      this.messageList = function(limitCount,offsetCount){
          var messageList = $q.defer();
          var url = 'app/tsSlotMessage/getList?limit=' + limitCount + '&offset=' + offsetCount;
          $http.get(url).success(function(data) {
          
              messageList.resolve(data);
          
          }).error(function(data) {
          
              messageList.reject("Failed to get Message List");
          
          });
          return messageList.promise;
      };
      /*this.VesselList = function(){
          var VesselList = $q.defer();
          var url='app/tsSlotMessage/getVesselList';
          $http.get(url).success(function(data) {
              VesselList.resolve(data);
          }).error(function(data) {
              VesselList.reject("Failed to get Vessel List");
          });
          return VesselList.promise;
      };*/
      this.VoyageList = function(selectedId){
          debugger;
          var VoyageList = $q.defer();
          var url='app/commonUtility/voyageList?vesselCode='+selectedId;
          $http.get(url).success(function(data) {
              VoyageList.resolve(data);
          }).error(function(data) {
              VoyageList.reject("Failed to get Voyage List");
          });
          return VoyageList.promise;
      };
      this.PolList = function(selectedId){
          debugger;
          var PolList = $q.defer();
          var url='app/tsSlotMessage/getPolList?voyage_id=' +selectedId;
          $http.get(url).success(function(data) {
              console.log("data");
              console.log(data);
              PolList.resolve(data);
          }).error(function(data) {
              PolList.reject("Failed to get PolList List");
          });
          return PolList.promise;
      };
      
      this.viewSlotMessage = function(selectedSlotList){
          var viewSlotMessage = $q.defer();
          var url = 'app/tsSlotMessage/viewSlotMessage';
          debugger;
              $http.post(url,selectedSlotList).success(function(data) {
                  
                  console.log("ts slot msg");
                  console.log(data);
                  viewSlotMessage.resolve(data);
          }).error(function(data) {
                  viewSlotMessage.reject("Failed to get PolList List");
          });
          return viewSlotMessage.promise;
      };
      this.exportSlotMessage = function(selectedSlotList){
          var viewSlotMessage = $q.defer();
          var url = 'app/tsSlotMessage/exportSlotMessage';
              $http.post(url,selectedSlotList).success(function(data) {
                  viewSlotMessage.resolve(data);
          }).error(function(data) {
                  viewSlotMessage.reject("Failed to get PolList List");
          });
          return viewSlotMessage.promise;
      };
  });
  
  
app.controller('tsslotMessageCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$timeout,reportHeaderService) {

    $scope.pageCounters = [ 5, 10, 15, 25, 50, 100, 150, 200, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.slotMessageList = [];
    $scope.serviceList = []; 
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.potList = [];
    $scope.fpodList = [];
    $scope.slotList = [];
    $scope.customerList = [];
    
    $scope.columnHeader = [];
    $scope.messageHeaderList = [];
    $scope.isCollapsed = false;
    
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $scope.downloadFile = function() {
        $("#tbPdfExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
    }
    
    $scope.downloadNewFile = function() {
        $("#tbnewExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbnewExport').simulateClick('click');
    }
  
    $scope.slotMsgChkAll = false;
    $scope.slotMsgCheck = false;
    $scope.reportHeader={
            vesselCode : '',
            voyage:'',
            portOfOrgin : '',
            portOfDischarge:'',
            portOfDestination:'',
            mlocode:'',
            fromDate:'',
            toDate:'',
            container_no:''
    };
 
    $scope.selectedObj = {};
    
    $scope.selectedSlotList={
            vesselCode : '',
            voyage:'',
            portOfOrgin : '',
            portOfDischarge:'',
            portOfDestination:'',
            mlocode:'',
            fromDate:'',
            toDate:'',
            container_no:''
    };
    
    
    //Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    
    $scope.getList = function() {
        debugger;
    //    var messageList = $q.defer();
        var url = 'app/tsSlotMessage/getList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            $scope.slotMessageList = $scope.slotMessageList.concat(data.slotMessageList);
            //    $scope.serviceList = data.serviceList;
                $scope.customerList =  data.mloList; 
             //   $scope.slotList = data.mloList; 
                $scope.messageHeaderList = data.reportList; 
                console.log($scope.messageHeaderList);
        
        }).error(function(data) {
        
           // messageList.reject("Failed to get Message List");
        
        });
        
      /*  $scope.recievedData = reportHeaderService.messageList($scope.limitCount,$scope.offsetCount);
        $scope.recievedData.then(function(data){
            if(!utilsService.isUndefinedOrNull(data.slotMessageList)){
                $scope.slotMessageList = $scope.slotMessageList.concat(data.slotMessageList);
            //    $scope.serviceList = data.serviceList;
                $scope.customerList =  data.mloList; 
             //   $scope.slotList = data.mloList; 
                $scope.messageHeaderList = data.reportList; 
                console.log($scope.messageHeaderList);
            }else{
                logger.log("No Records Found!")
            }
        });*/
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

  
    
    var reportObj = angular.copy($scope.reportHeader,reportObj);
    var arrayOfValues = Object.keys(reportObj);
    $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
      var _lastUpdatedValue = null;
      angular.forEach(watchGroupList, function(value) {
          if (newValuesObj[value] != oldValuesObj[value])
              _lastUpdatedValue = value;
      });
      $scope.selectedObj = newValuesObj;
      return _lastUpdatedValue;
  };
  
  $scope.loadDropDown = function(changedVariable) {
      debugger;
      switch (changedVariable) {
          case "serviceName":
              /*$scope.temp = reportHeaderService.VesselList();
              $scope.temp.then(function(data){
                  $scope.vesselList = data.vesselNameList;
              });*/
              break;
          case "vesselCode":
            
              $scope.temp = reportHeaderService.VoyageList($scope.selectedObj.vesselCode);
              $scope.temp.then(function(data){
                  $scope.voyageList = data.voyageList; 
              });
              break;
          case "voyage":
              debugger;
              $scope.temp = reportHeaderService.PolList($scope.selectedObj.voyage);
              $scope.temp.then(function(data){
                  console.log("port data");
                  console.log(data);
                  $scope.polList  = data.polList;
                  $scope.podList  = data.podList;
                  $scope.fpodList = data.podList;
                  $scope.potList = data.podList;
                  $scope.reportHeader.portOfOrgin='';
                  $scope.reportHeader.portOfDischarge='';
                  $scope.reportHeader.portOfDestination='';
              });
              break;
      }
  };

  $scope.$watchCollection('reportHeader', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      debugger;
      if (angular.isDefined(last_changed)) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);

  $scope.view = function(){
      
      if($scope.reportHeader.vesselCode==null || $scope.reportHeader.vesselCode==undefined || $scope.reportHeader.vesselCode==""){
          logger.logError('Please Select Vessel!');
      }else if($scope.reportHeader.voyage==null || $scope.reportHeader.voyage==undefined || $scope.reportHeader.voyage==''){
          logger.logError('Please Select Voyage!');
      }
      else{
       
          $scope.reportHeader.fromDate = $('#fromDate').val();
          $scope.reportHeader.toDate = $('#toDate').val();
           $scope.reportHeaderNew = angular.copy($scope.reportHeader);
           
           
          if($scope.reportHeaderNew.portOfOrgin.indexOf("-")!=-1){
          var portOfOrg= ($scope.reportHeaderNew.portOfOrgin).split('-');
          $scope.reportHeaderNew.portOfOrgin        =  portOfOrg[0] ;
          }
          if($scope.reportHeaderNew.portOfDischarge.indexOf("-")!=-1){
          var portOfDis= ($scope.reportHeaderNew.portOfDischarge).split('-');
          $scope.reportHeaderNew.portOfDischarge =  portOfDis[0] ;
          }
          if($scope.reportHeaderNew.portOfDestination.indexOf("-")!=-1){
          var portOfDes= ($scope.reportHeaderNew.portOfDestination).split('-');
          $scope.reportHeaderNew.portOfDestination =  portOfDes[0] ;
          }
         // $scope.selectedSlotList.polSeqNumber = code[1];
          $scope.reportHeaderNew.fromDate = $('#fromDate').val();
          $scope.reportHeaderNew.toDate = $('#toDate').val();
          console.log("request hdr");
          console.log($scope.reportHeaderNew);
          var url = 'app/tsSlotMessage/viewSlotMessage';
         
              $http.post(url,$scope.reportHeaderNew).success(function(data) {
                  debugger;
                  console.log("ts slot msg");
                  console.log(data);
                  $scope.slotMessageList = data.slotMessageList;
                  angular.copy($scope.messageHeaderList,$scope.columnHeader);
          }).error(function(data) {
                  viewSlotMessage.reject("Failed to get PolList List");
          });
  
          /*$scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.reportHeader);  
          $scope.slotMessageList.then(function(data){
              $scope.slotMessageList = data.slotMessageList;
              angular.copy($scope.messageHeaderList,$scope.columnHeader);
          });*/
          
          $scope.itemsByPage = 150;
      }
    };
    
  
  $scope.resetAll = function(){
      $('#vessel_select').find('.fa-remove').click();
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
  
  $scope.filterColumn = function(){
      debugger;
      if($scope.selectedVisibility.length > 0){
          angular.forEach($scope.selectedVisibility,function(value){
              
              var checkedValue  = $scope.messageHeaderList[value].visible;
              $scope.columnHeader[value].visible  = checkedValue;
                       
          });     
      }
      else{
          angular.copy($scope.messageHeaderList,$scope.columnHeader);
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
  
  $scope.fileUpload=function(){
      ngDialog.close();
      ngDialog.open({
          template : 'fileModal',
          scope :$scope
      });
  };
  $scope.fileNewUpload=function(){
      ngDialog.close();
      ngDialog.open({
          template : 'fileNewModal',
          scope :$scope
      });
  };
  $rootScope.uploadnewSlotMessage =function(){
      ngDialog.close();
      var excelfile=$scope.excelfile;
      var fileExtension= excelfile.name;
      var fName=[];
              
              var frmData=new FormData();
              frmData.append("file",excelfile);
              $.ajax({
                  type : "POST",
                  url : "app/tsSlotMessage/uploadnewfile",
                  data : frmData,
                  contentType: false,
                  processData: false,
                  success : function(result) {
                      if(result.success){
                          logger.logSuccess(result.message);
                      }else{
                          logger.logError(result.message);    
                      }
                      
                      }
                 
              });
          
          
      
  }
  $scope.downloadNewFile = function() {
      $("#tbnewExport").bind('click', function() {
          //  alert('clicked');

      });
      $('#tbnewExport').simulateClick('click');
  }
  $scope.fileNewUpload=function(){
      ngDialog.close();
      ngDialog.open({
          template : 'fileNewModal',
          scope :$scope
      });
  };
  
  $rootScope.uploadFile = function(element){
      $scope.excelfile = element.files[0];
  }
  
  $rootScope.closeFileDialog = function() {
      ngDialog.close();
   };
   
   $rootScope.uploadnewSlotMessage =function(){
       ngDialog.close();
       var excelfile=$scope.excelfile;
       var fileExtension= excelfile.name;
       var fName=[];
               
               var frmData=new FormData();
               frmData.append("file",excelfile);
               $.ajax({
                   type : "POST",
                   url : "app/tsSlotMessage/uploadnewfile",
                   data : frmData,
                   contentType: false,
                   processData: false,
                   success : function(result) {
                       if(result.success){
                           logger.logSuccess(result.message);
                       }else{
                           logger.logError(result.message);    
                       }
                       
                       }
                  
               });
           
           
       
   }
   
   
   $rootScope.uploadSlotMessage =function(){
       ngDialog.close();
       var excelfile=$scope.excelfile;
       var fileExtension= excelfile.name;
       var fName=[];
               
               var frmData=new FormData();
               frmData.append("file",excelfile);
               $.ajax({
                   type : "POST",
                   url : "app/tsSlotMessage/uploadfile",
                   data : frmData,
                   contentType: false,
                   processData: false,
                   success : function(result) {
                       if(result.success){
                           logger.logSuccess(result.message);
                       }else{
                           logger.logError(result.message);    
                       }
                       
                       }
                  
               });
           
           
       
   }
   
   $scope.reset = function(){
       $scope.reportHeader.portOfOrgin = '';
     
       $scope.reportHeader.voyage = '';
       $scope.reportHeader.portOfDischarge = '';
       $scope.reportHeader.mlocode = '';
       $scope.reportHeader.vesselCode = '';
       $scope.reportHeader.portOfDestination = '';      
       $scope.slotMessageList = [];
   };
   
   $scope.exportSMExcel = function(){
       
      
       if($scope.reportHeader.vesselCode==''){
           logger.logError('Please Select Vessel!');
       }else if($scope.reportHeader.voyage==''){
           logger.logError('Please Select Voyage!');
       }
       else{
           $scope.reportHeader.fromDate = $('#fromDate').val();
           $scope.reportHeader.toDate = $('#toDate').val();
            $scope.reportHeaderNew = angular.copy($scope.reportHeader);
            
            
           if($scope.reportHeaderNew.portOfOrgin.indexOf("-")!=-1){
           var portOfOrg= ($scope.reportHeaderNew.portOfOrgin).split('-');
           $scope.reportHeaderNew.portOfOrgin        =  portOfOrg[0] ;
           }
           if($scope.reportHeaderNew.portOfDischarge.indexOf("-")!=-1){
           var portOfDis= ($scope.reportHeaderNew.portOfDischarge).split('-');
           $scope.reportHeaderNew.portOfDischarge =  portOfDis[0] ;
           }
           if($scope.reportHeaderNew.portOfDestination.indexOf("-")!=-1){
           var portOfDes= ($scope.reportHeaderNew.portOfDestination).split('-');
           $scope.reportHeaderNew.portOfDestination =  portOfDes[0] ;
           }
          // $scope.selectedSlotList.polSeqNumber = code[1];
           $scope.reportHeaderNew.fromDate = $('#fromDate').val();
           $scope.reportHeaderNew.toDate = $('#toDate').val();
           
           
           $http.post('app/tsSlotMessage/excelExport', $scope.reportHeaderNew).success(function(data) {
               if (data.success == true) {
                   $("#slotExport").bind('click', function() {
                   });
                   $('#slotExport').simulateClick('click');
                   logger.logSuccess("Exported successfully!");
               }else{
                   logger.logError("Failed to Export!..");
               }
               
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       }
       
   };
   
   $scope.bulkView = function(){
    /*   if($scope.reportHeader.portOfOrgin.indexOf("-")!=-1){
           var code = ($scope.reportHeader.portOfOrgin).split('-');
           $scope.reportHeader.portOfOrgin        =  code[0] ;
           $scope.reportHeader.polSeqNumber = code[1];
       }
      

       $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.reportHeader);  
       $scope.slotMessageList.then(function(data){
           debugger;
           $scope.slotMessageList = data.slotMessageList;
           angular.copy($scope.messageHeaderList,$scope.columnHeader);
       });*/

       
       if($scope.reportHeader.vesselCode==null || $scope.reportHeader.vesselCode==undefined || $scope.reportHeader.vesselCode==""){
           logger.logError('Please Select Vessel!');
       }else if($scope.reportHeader.voyage==null || $scope.reportHeader.voyage==undefined || $scope.reportHeader.voyage==''){
           logger.logError('Please Select Voyage!');
       }
       else{
        
           $scope.reportHeader.fromDate = $('#fromDate').val();
           $scope.reportHeader.toDate = $('#toDate').val();
            $scope.reportHeaderNew = angular.copy($scope.reportHeader);
            
            
           if($scope.reportHeaderNew.portOfOrgin.indexOf("-")!=-1){
           var portOfOrg= ($scope.reportHeaderNew.portOfOrgin).split('-');
           $scope.reportHeaderNew.portOfOrgin        =  portOfOrg[0] ;
           }
           if($scope.reportHeaderNew.portOfDischarge.indexOf("-")!=-1){
           var portOfDis= ($scope.reportHeaderNew.portOfDischarge).split('-');
           $scope.reportHeaderNew.portOfDischarge =  portOfDis[0] ;
           }
           if($scope.reportHeaderNew.portOfDestination.indexOf("-")!=-1){
           var portOfDes= ($scope.reportHeaderNew.portOfDestination).split('-');
           $scope.reportHeaderNew.portOfDestination =  portOfDes[0] ;
           }
          // $scope.selectedSlotList.polSeqNumber = code[1];
           $scope.reportHeaderNew.fromDate = $('#fromDate').val();
           $scope.reportHeaderNew.toDate = $('#toDate').val();
           console.log("request hdr");
           console.log($scope.reportHeaderNew);
           var url = 'app/tsSlotMessage/viewSlotMessage';
          
               $http.post(url,$scope.reportHeaderNew).success(function(data) {
                   debugger;
                   console.log("ts slot msg");
                   console.log(data);
                   $scope.slotMessageList = data.slotMessageList;
                   angular.copy($scope.messageHeaderList,$scope.columnHeader);
           }).error(function(data) {
                   viewSlotMessage.reject("Failed to get PolList List");
           });
   
           /*$scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.reportHeader);  
           $scope.slotMessageList.then(function(data){
               $scope.slotMessageList = data.slotMessageList;
               angular.copy($scope.messageHeaderList,$scope.columnHeader);
           });*/
           
           $scope.itemsByPage = 150;
       }
     
       $scope.itemsByPage = 1000;
   };
   
   $scope.slotchkAll=false;
   $scope.checkSlotMsgAll = function (slotMessageItems,selectedAll) {
       if (selectedAll) {
           $scope.selectedAll=true;
       } else {
           $scope.selectedAll = false;
       }
       
       angular.forEach($scope.slotMessageList, function (slot) {
           slot.select = $scope.selectedAll;
       });
       
   };
   
   $scope.slotchk=false;
   $scope.checkSlotMsg = function (chkMsgSlot) {
       if(chkMsgSlot==true){
           slot.select = true;
       }else{
           slot.select = false;
       }
   };
   
   $scope.bulkDeleteList = [];
   
   var isDelete = false;
   $scope.bulkDelete = function(){
       angular.forEach($scope.slotMessageList, function (slot) {
           if(slot.select==true){
               isDelete = slot.select;
           }else{
               slot.select = false;
           }
       });
       
       console.log(isDelete);
       if(isDelete==false){
           logger.logError("Please Select Atleast One Row!");
       }else{
           ngDialog.openConfirm().then(function() {
           $http.post('app/tsSlotMessage/bulkDelete', $scope.slotMessageList).success(function(result) {
               if (result.success) {
                   logger.logSuccess(result.message);
                   $state.reload();
               } 
           }).error(function(result) {
               logger.logError(result.message);
           });
           }, function(reason) {
               console.log('Modal promise rejected. Reason: ', reason);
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

