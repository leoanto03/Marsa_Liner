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
          var url = 'app/slotMessage/messageList?limit=' + limitCount + '&offset=' + offsetCount;
          $http.get(url).success(function(data) {
          
              messageList.resolve(data);
          
          }).error(function(data) {
          
              messageList.reject("Failed to get Message List");
          
          });
          return messageList.promise;
      };
      /*this.VesselList = function(){
          var VesselList = $q.defer();
          var url='app/slotMessage/getVesselList';
          $http.get(url).success(function(data) {
              VesselList.resolve(data);
          }).error(function(data) {
              VesselList.reject("Failed to get Vessel List");
          });
          return VesselList.promise;
      };*/
      this.VoyageList = function(selectedId){
          var VoyageList = $q.defer();
          var url='app/commonUtility/voyageList?vesselCode='+selectedId;
          $http.get(url).success(function(data) {
              console.log(data);
              VoyageList.resolve(data);
          }).error(function(data) {
              VoyageList.reject("Failed to get Voyage List");
          });
          return VoyageList.promise;
      };
      this.PolList = function(selectedId){
          var PolList = $q.defer();
          var url='app/slotMessage/getPolList?voyage_id=' +selectedId;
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
          var url = 'app/slotMessage/viewSlotMessage';
              $http.post(url,selectedSlotList).success(function(data) {
                  viewSlotMessage.resolve(data);
          }).error(function(data) {
                  viewSlotMessage.reject("Failed to get PolList List");
          });
          return viewSlotMessage.promise;
      };
      this.exportSlotMessage = function(selectedSlotList){
          var viewSlotMessage = $q.defer();
          var url = 'app/slotMessage/exportSlotMessage';
              $http.post(url,selectedSlotList).success(function(data) {
                  viewSlotMessage.resolve(data);
          }).error(function(data) {
                  viewSlotMessage.reject("Failed to get PolList List");
          });
          return viewSlotMessage.promise;
      };
  });
  
  
app.controller('slotMessageCtrl', function($filter,$scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$timeout,reportHeaderService) {

   // $scope.pageCounters = [ 10, 15, 20, 25, 50, 75, 100, 150, 500, 1000 ,10000];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 10000;
    $scope.isPagination=true;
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
    
    $scope.slotMsgChkAll = false;
    $scope.slotMsgCheck = false;
    
    
    $('#report_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
        
    });
    
    $scope.reportHeader={
            serviceName : '',
            pol : '',
            pod:'',
            customer:'',
            vessel:'',
            pot:'',
            fpod:'',
            voyage:'',
            slot:'',
            containerNo:'',
            reportDate: '',
    };
    
    $scope.selectedObj = {};
    
    $scope.selectedSlotList={
            sectorCode:'',
            vesselCode:'',
            voyageCode:'',
            pol:'',
            polSeqNumber:'',
            pod:'',
            fpod:'' ,
            slotAC:'',
            mlo:'',
            containerNo:'',
            reportDate:'',
    };
    
    
    
    
    
    $scope.voyageId='';
    $scope.portIsoCode='';
    $scope.viewUpdateCustomer = function(reportHeader) {
        
        $scope.reportHeader.reportDate = $('#reportDate').val();
        if(reportHeader.vessel==''){
            logger.logError('Please Select Vessel!');
        }else if(reportHeader.voyage==''){
            logger.logError('Please Select Voyage!');
        }
        else{
        $state.go('app.operations.loading.slotmsg-update-customer',({ 'reportDate':reportHeader.reportDate,'vessel': reportHeader.vessel,'voyage':reportHeader.voyage,'pol':reportHeader.pol,'pod':reportHeader.pod,'fpod':reportHeader.fpod,'slot':reportHeader.slot,'customer':reportHeader.customer}));
        }
    }

    
    //Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    
    $http.get('app/commonUtility/getPortISO_portList').success(function(data) {
        $scope.isoList = data; 
    });
    
    var url = 'app/slotMessage/reportDesign';
    $http.get(url).success(function(data) {
        $scope.messageHeaderList = data.reportList; 
    });
    var url = 'app/slotMessage/agentOruser';
    $http.get(url).success(function(data) {
        $scope.agent=data;
    });
    $scope.getList = function() {
        $scope.recievedData = reportHeaderService.messageList($scope.limitCount,$scope.offsetCount);
        $scope.recievedData.then(function(data){
            if(!utilsService.isUndefinedOrNull(data.slotMessageList)){
                $scope.slotMessageList = $scope.slotMessageList.concat(data.slotMessageList);
                $scope.serviceList = data.serviceList;
                $scope.customerList =  data.mloList; 
                $scope.slotList = data.mloList; 
            //    $scope.messageHeaderList = data.reportList; 
                console.log("Report header *******");
                console.log(data.reportList);
            }else{
                logger.log("No Records Found!")
            }
        });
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
      switch (changedVariable) {
          case "serviceName":
              /*$scope.temp = reportHeaderService.VesselList();
              $scope.temp.then(function(data){
                  $scope.vesselList = data.vesselNameList;
              });*/
              break;
          case "vessel":
              $scope.temp = reportHeaderService.VoyageList($scope.selectedObj.vessel);
              $scope.temp.then(function(data){
                  $scope.voyageList = data; 
              });
              break;
          case "voyage":
              $scope.temp = reportHeaderService.PolList($scope.selectedObj.voyage);
              $scope.temp.then(function(data){
                  $scope.polList  = data.polList;
                  $scope.podList  = data.podList;
                  $scope.fpodList = data.podList;
                  $scope.potList = data.podList;
                  if($scope.agent){
                  angular.forEach($scope.polList, function(value, key) {
                      if(key==0){
                          $scope.podList=[];
                      }
                     
                      var arr=value.id.split("-")
                      var obj = $filter('filter')($scope.podList, {
                          id :  arr[0]
                      },true);
                      if(obj==undefined || obj==null ||  obj.length==0 ){
                     
                      $scope.podList.push({"id":arr[0],"text":arr[0]});
                      
                      }
                  });
                  }
              });
              
              break;
          case "pol":
              if($scope.agent && ($scope.selectedObj.pol!='' && $scope.selectedObj.pol!=undefined && $scope.selectedObj.pol!=null)){
              $scope.podList  = $scope.potList;
              }else if($scope.agent){
                  angular.forEach($scope.polList, function(value, key) {
                      if(key==0){
                          $scope.podList=[];
                      }
                     
                      var arr=value.id.split("-")
                      var obj = $filter('filter')($scope.podList, {
                          id :  arr[0]
                      },true);
                      if(obj==undefined || obj==null ||  obj.length==0 ){
                     
                      $scope.podList.push({"id":arr[0],"text":arr[0]});
                      
                      }
                  });
                  }
              break;
      }
  };

  $scope.$watchCollection('reportHeader', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed)) {
          $scope.loadDropDown(last_changed);
          if(last_changed!=null && last_changed!=undefined && last_changed!=''){
              $scope.rowCollection=[];            
          }
      }
      }
  },true);

  $scope.view = function(){
      
      $scope.reportHeader.reportDate = $('#reportDate').val();
      
      $scope.isBulkView=false;
      var searchCond=false;
      if($scope.reportHeader.containerNo==null || $scope.reportHeader.containerNo=='')
      {
          searchCond=true;
      } 
    if(searchCond){
          if($scope.reportHeader.vessel==null || $scope.reportHeader.vessel==undefined || $scope.reportHeader.vessel==""){
              logger.logError('Please Select Vessel!');
             
          }else if($scope.reportHeader.voyage==null || $scope.reportHeader.voyage==undefined || $scope.reportHeader.voyage==''){
              logger.logError('Please Select Voyage!');
              
          }/*else if($scope.agent  && $scope.reportHeader.pol == ''){
              logger.logError('Please Select Pol!');
          }*/else{

              var code = ($scope.reportHeader.pol).split('-');
              $scope.selectedSlotList.pol        =  code[0] ;
              $scope.selectedSlotList.polSeqNumber = code[1];
              $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
              $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
              $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
              $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
              $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
              $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
              $scope.selectedSlotList.containerNo     =  $scope.reportHeader.containerNo;   
              $scope.selectedSlotList.reportDate     =  $scope.reportHeader.reportDate;
              $scope.selectedSlotList.polIso     =  $scope.reportHeader.polIso;
              $scope.selectedSlotList.podIso     =  $scope.reportHeader.podIso;
              
      
              $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.selectedSlotList);  
              $scope.slotMessageList.then(function(data){
                  $scope.slotMessageList = data.slotMessageList;
                  console.log(data.slotMessageList);
                  angular.copy($scope.messageHeaderList,$scope.columnHeader);
                  $scope.rowCollection = data.slotMessageList;
                  console.log($scope.columnHeader);
              });
              
              $scope.itemsByPage = 150;
          }   
          
    }
      else{

          var code = ($scope.reportHeader.pol).split('-');
          $scope.selectedSlotList.pol        =  code[0] ;
          $scope.selectedSlotList.polSeqNumber = code[1];
          $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
          $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
          $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
          $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
          $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
          $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
          $scope.selectedSlotList.containerNo     =  $scope.reportHeader.containerNo;
          $scope.selectedSlotList.reportDate     =  $scope.reportHeader.reportDate;
          $scope.selectedSlotList.polIso     =  $scope.reportHeader.polIso;
          $scope.selectedSlotList.podIso     =  $scope.reportHeader.podIso;
  
          $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.selectedSlotList);  
          $scope.slotMessageList.then(function(data){
              $scope.slotMessageList = data.slotMessageList;
              angular.copy($scope.messageHeaderList,$scope.columnHeader);
              $scope.rowCollection = data.slotMessageList;
          });
          
          $scope.itemsByPage = 150;
      }
    };
    
  
  $scope.resetAll = function(){
      $('#vessel_select').find('.fa-remove').click();
  };
  
  $scope.add = function(){
	  
	  $location.path("/EDI/fileCompare");
  }
  
  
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
  
  $rootScope.uploadFile = function(element){
      $scope.excelfile = element.files[0];
  }
  
  $rootScope.closeFileDialog = function() {
      ngDialog.close();
   };
   
   $rootScope.uploadSlotMessage =function(){
       ngDialog.close();
       var excelfile=$scope.excelfile;
       var fileExtension= excelfile.name;
       var fName=[];
       fName=fileExtension.split(".");
 
               var frmData=new FormData();
               frmData.append("file",excelfile);
               $.ajax({
                   type : "POST",
                   url : "app/slotMessage/uploadfile",
                   data : frmData,
                   contentType: false,
                   processData: false,
//                   success : function(result) {
//                       if(result.success){
//                           logger.logSuccess(result.message);
//                       }else{
//                           logger.logError(result.message);    
//                       }
//                       
//                       }
                   
                   success : function(result) {
                       // NEW: Check if variance was detected
                       if (result.hasVariance) {
                           $scope.varianceRows = result.varianceList;
                           $scope.loadingSummaryView = {
                               vessel: result.vessel,
                               voyage: result.voyage
                           };
                           
                           // Open the variance modal
                           ngDialog.open({
                               template : 'varianceModal',
                               scope : $scope,
                               className: 'ngdialog-theme-default custom-width-90' // Custom class for wide table
                           });
                           logger.logError(result.message); // Show the warning toast
                       } 
                       // Existing logic
                       else if(result.success){
                           logger.logSuccess(result.message);
                       } else {
                           logger.logError(result.message);    
                       }
                   }
                   
                  
               });
         
           
       
   }
   
   $scope.reset = function(){
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       $scope.reportHeader.pol = '';
       $scope.reportHeader.pot = '';
       $scope.reportHeader.voyage = '';
       $scope.reportHeader.pod = '';
       $scope.reportHeader.customer = '';
       $scope.reportHeader.vessel = '';
       $scope.reportHeader.fpod = '';
       $scope.reportHeader.slot = '';
       $scope.slotMessageList = [];
       $scope.reportHeader.containerNo='';  
       $scope.reportHeader.reportDate='';
   };
   
   $scope.isSMExporting = false;
   $scope.exportSMExcel = function(){
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       var code = ($scope.reportHeader.pol).split('-');
       $scope.selectedSlotList.pol        =  code[0] ;
       $scope.selectedSlotList.polSeqNumber = code[1];
       $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
       $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
       $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
       $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
       $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
       $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
       $scope.selectedSlotList.containerNo     =  $scope.reportHeader.containerNo;
       $scope.selectedSlotList.reportDate     =  $scope.reportHeader.reportDate;
       $scope.selectedSlotList.polIso     =  $scope.reportHeader.polIso;
       $scope.selectedSlotList.podIso     =  $scope.reportHeader.podIso;
       
       var searchCond=false;
       if($scope.reportHeader.containerNo==null || $scope.reportHeader.containerNo=='')
       {
           searchCond=true;
       } 
     if(searchCond){
               if($scope.reportHeader.vessel==''){
                   logger.logError('Please Select Vessel!');
               }else if($scope.reportHeader.voyage==''){
                   logger.logError('Please Select Voyage!');
               }else{
	               $scope.isSMExporting = true;
                   $http.post('app/slotMessage/excelExport', $scope.selectedSlotList).success(function(data) {
                       if (data.success == true) {
                           $("#slotExport").bind('click', function() {
                           });
                           $('#slotExport').simulateClick('click');
                           logger.logSuccess("Exported successfully!");
                       }else{
                           logger.logError("Failed to Export!..");
                       }
                       $scope.isSMExporting = false;
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                       $scope.isSMExporting = false;
                   });
               }
           }
       else{
           $http.post('app/slotMessage/excelExport', $scope.selectedSlotList).success(function(data) {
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
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       $scope.isBulkView=true;
       $scope.itemsByPage =10000;
       $scope.offsetCount = 10000;
       $scope.limitCount = 10000;
       $scope.isPagination=false;
       $('#itemsByPage').val(10000);
       var searchCond=false;
       $( "#bulk-view" ).load( "<%@include file='/views/layout/panel-footer.jsp'%>" );
       if($scope.reportHeader.containerNo==null || $scope.reportHeader.containerNo=='')
       {
           searchCond=true;
       } 
     if(searchCond){
         
         $scope.rowCollection=[];
               if($scope.reportHeader.vessel==''){
                   logger.logError('Please Select Vessel!');
               }else if($scope.reportHeader.voyage==''){
                   logger.logError('Please Select Voyage!');
               }else if($scope.agent  && $scope.reportHeader.pol == ''){
                   logger.logError('Please Select Pol!');
               }else{
                   
                       var code = ($scope.reportHeader.pol).split('-');
                       $scope.selectedSlotList.pol        =  code[0] ;
                       $scope.selectedSlotList.polSeqNumber = code[1];
                       $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
                       $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
                       $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
                       $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
                       $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
                       $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
                       $scope.selectedSlotList.containerNo=  $scope.reportHeader.containerNo;   
                       $scope.selectedSlotList.reportDate=  $scope.reportHeader.reportDate;
                       $scope.selectedSlotList.polIso     =  $scope.reportHeader.polIso;
                       $scope.selectedSlotList.podIso     =  $scope.reportHeader.podIso;
                       
                       $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.selectedSlotList);  
                       $scope.slotMessageList.then(function(data){
                           $scope.slotMessageList = data.slotMessageList;
                           angular.copy($scope.messageHeaderList,$scope.columnHeader);
                           $scope.slotMessageLazyList = data.slotMessageList;
                       });
                       $scope.itemsByPage =  10000;
     
               }
              }else{
                   var code = ($scope.reportHeader.pol).split('-');
                   $scope.selectedSlotList.pol        =  code[0] ;
                   $scope.selectedSlotList.polSeqNumber = code[1];
                   $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
                   $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
                   $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
                   $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
                   $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
                   $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
                   $scope.selectedSlotList.containerNo=  $scope.reportHeader.containerNo;
                   $scope.selectedSlotList.reportDate=  $scope.reportHeader.reportDate;
                   $scope.selectedSlotList.polIso     =  $scope.reportHeader.polIso;
                   $scope.selectedSlotList.podIso     =  $scope.reportHeader.podIso;
                   
                   $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.selectedSlotList);  
                   $scope.slotMessageList.then(function(data){
                       $scope.slotMessageList = data.slotMessageList;
                       angular.copy($scope.messageHeaderList,$scope.columnHeader);
                       $scope.slotMessageLazyList = data.slotMessageList;
                   });
                   $scope.itemsByPage = 10000;
               }
  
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
   
   
   
/*   $scope.deleteRow = function(vesselCode,vesAppId, index) {
       ngDialog.openConfirm().then(function() {
           var url = 'app/vesselMaster/delete?vesselCode=' + vesselCode + '&vesAppId=' + vesAppId;
           $http.get(url).success(function(data) {
               if (data == true) {
                   $scope.displayedCollection.splice(index, 1);
                   logger.logSuccess("Vessel master deleted successfully");
               } else {
                   logger.logError("You Can't Delete this Record, Related Data Exist");
               }
           }).error(function(data) {
               logger.logGeneric(data.message, data.type);
               // logger.logSuccess("Error in Delete Vessel Master!");
           });
           console.log('Modal promise resolved. Value: ');
       }, function(reason) {
           console.log('Modal promise rejected. Reason: ', reason);
       });

   };*/
   
   
   
   
   $scope.bulkDeleteList = [];
   
   var isDelete = false;
   $scope.bulkDelete = function(){
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
      
       angular.forEach($scope.slotMessageList, function (slot) {
           if(slot.select==true){
               isDelete = slot.select;
           }else{
               slot.select = false;
           }
       });
       if($scope.agent  && $scope.reportHeader.pol == ''){
           logger.logError('Please Select Pol!');
       }else  if(isDelete==false){
           logger.logError("Please Select Atleast One Row!");
       }else{
           ngDialog.openConfirm().then(function() {
               $http.post('app/slotMessage/bulkDelete', $scope.slotMessageList).success(function(result) {
                   if (result.message!="") {
                       logger.logSuccess(result.message);
                       $state.reload();
                   } 
               }).error(function(result) {
                   console.log("data" + result);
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
   
  /*var url = 'app/slotMessage/messageList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
  $http.get(url).success(function(data) {
      if (data.success == true && !utilsService.isUndefinedOrNull(data.slotMessageList)) {
          $scope.slotMessageList = $scope.slotMessageList.concat(data.slotMessageList);
          $scope.serviceList = data.serviceList;
          $scope.vesselNameList = data.vesselNameList;
          $scope.intializeSelectivity('service_select',data.serviceList);
          $scope.intializeSelectivity('customer_select',data.mloList);
          $scope.intializeSelectivity('slot_select',data.mloList);
          $scope.messageHeaderList = data.reportList; 
      }
  }).error(function(data) {
      logger.logError("Error Please Try Again");
  });*/
  
  
//Vessel Auto Complete Select Box Click Function
  /* $(document).on('selectivity-selected',function(obj){
         if(obj.target.id == "service_select"){
             var url='app/slotMessage/getVesselList?sector_code=' +obj.item.id;
             $scope.selectedSlotList.sectorCode=obj.item.id;
             $http.get(url).success(function(data){
                 if (data.success == true){
                     $scope.intializeSelectivity('vessel_select',data.vesselNameList);
                     $scope.clearSelectivity();
                 } 
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });  
         }
       else if(obj.target.id == "vessel_select"){
           var url='app/slotMessage/getVoyageList?vessel_code=' +obj.item.id;
           $scope.selectedSlotList.vesselCode=obj.item.id;
           $http.get(url).success(function(data){
               if (data.success == true){
                   $scope.voyageList = data.voyageList;
                   $scope.intializeSelectivity('voyage_select',data.voyageList);
                   $scope.clearSelectivity();
               } 
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });    
       }
       else if(obj.target.id == "voyage_select"){
           var url='app/slotMessage/getPolList?voyage_id=' +obj.item.id;
           $scope.selectedSlotList.voyageCode=obj.item.id;
           $scope.voyageId=obj.item.id;
           
           $http.get(url).success(function(data){
               if (data.success == true){
                   $scope.polList = data.polList;
                   $scope.intializeSelectivity('pol_select',data.polList);
                   $scope.intializeSelectivity('pod_select',data.podList);
                   $scope.intializeSelectivity('fpod_select',data.podList);
                                       
                   $scope.clearSelectivity();
               } 
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       }
       else if(obj.target.id == "pol_select"){
           $scope.portIsoCode = obj.item.id;
           var code = (obj.item.id).split('-');
           $scope.selectedSlotList.pol = code[0];
           $scope.selectedSlotList.polSeqNumber=code[1]; 
       }
       else if(obj.target.id == "pod_select"){
           $scope.selectedSlotList.pod=obj.item.id;
       }
       else if(obj.target.id == "fpod_select"){
           $scope.selectedSlotList.fpod=obj.item.id;
       }
       else if(obj.target.id == "slot_select"){
           $scope.selectedSlotList.slotAC=obj.item.id;
       }
       else if(obj.target.id == "customer_select"){
           $scope.selectedSlotList.mlo=obj.item.id;
           console.log($scope.selectedSlotList);
       }
   });*/
   
   
  /* $scope.intializeSelectivity = function(id,list){
       $('#'+id).selectivity({
           allowClear: true,
           items:list,
           placeholder: ''
       });
   };*/
  
  /*$scope.clearSelectivity = function(){
  $('.fa-remove').on('click',function(){
      var element=$(this).closest('.selectivity-slot');
      if($(element).hasClass('service_sel')){
          $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel)').selectivity('destroy');
          $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel)').selectivity({'items':[]});
      }
      else if($(element).hasClass('vessel_sel')){
          $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel,.vessel_sel)').selectivity('destroy');
          $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel,.vessel_sel)').selectivity({'items':[]});
          
      }
     else if($(element).hasClass('voyage_sel')){
         $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel,.voyage_sel,.vessel_sel)').selectivity('destroy');
         $('.selectivity-slot:not(.service_sel,.slot_sel,.customer_sel,.voyage_sel,.vessel_sel)').selectivity({'items':[]});
         
     }
     else if($(element).hasClass('pol_sel')){
         $('.pol_seq_sel,.customer_sel,.slot_sel').selectivity('destroy');
         $('.pol_seq_sel,.customer_sel,.slot_sel').selectivity({'items':[]});
         
     }
  });
  };*/
  
  /* $scope.updateMlo =function(){
  var url="app/slotMessage/updateMlo";
  $http.post(url,$scope.selectedSlotList).success(function(data){
      
  })
}*/
  
  /*OLd IMPLEMENTATION BY SUNDAR 
  
  $scope.exportData =function(){
      var url = 'app/slotMessage/excelExport';
      $http.post(url).success(function(data) {
          $("#tbPdfExport").bind('click', function () {
              //  alert('clicked');
                
             });
            $('#tbPdfExport').simulateClick('click');
      });
  };
  $.fn.simulateClick = function() {
      return this.each(function() {
  if('createEvent' in document) {
      var doc = this.ownerDocument,
          evt = doc.createEvent('MouseEvents');
      evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
      this.dispatchEvent(evt);
  } else {
      this.click(); // IE
  }
  });
  };
  
  
  // remove to the real data holder
  $scope.deleteRow = function(slotMessageDetailId, index) {
      
      ngDialog.openConfirm().then(function() {
          var myURL = 'app/vesselMaster/delete';
          $http({
              method : 'post',
              url : myURL,
              data : slotMessageDetailId,
          }).success(function(data) {
              if (data == true) {
                  var tableData = $scope.rowCollection;
                  $scope.slotMessageList.splice(index, 1);
                  logger.logSuccess("Slot Message Deleted Successfully");
              } else {
                  logger.logError("Error in Delete Slot Message!");
              }
          }).error(function(data) {
              logger.logSuccess("Error in Delete Slot Message!");
          });
          console.log('Modal promise resolved. Value: ');
      }, function(reason) {
          console.log('Modal promise rejected. Reason: ', reason);
      });

  };*/
  
  
  /*View Message*/
  /*var url = 'app/slotMessage/viewSlotMessage';
  $http.post(url,$scope.selectedSlotList).success(function(data) {
      if(data.success == true){
          $scope.slotMessageList = data.slotMessageList;
         // $scope.filterColumn();
          angular.copy($scope.messageHeaderList,$scope.columnHeader);
      }else{
          logger.logError("Error Please Try Again");
      }
  }).error(function(data) {
      logger.logError("Error Please Try Again");
  });*/
  
});




app.controller('slotMessageUpdateCustomerCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$timeout,reportHeaderService,$stateParams) {

    $scope.pageCounters = [ 10, 15, 20, 25, 50, 75, 100, 150, 500, 1000 ];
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
    
    $scope.slotMsgChkAll = false;
    $scope.slotMsgCheck = false;
    $scope.reportHeader={
            serviceName : '',
            pol : '',
            pod:'',
            customer:'',
            vessel:'',
            pot:'',
            fpod:'',
            voyage:'',
            slot:'',
            reportDate:'',
    };
    
    $scope.selectedObj = {};
    
    $scope.selectedSlotList={
            sectorCode:'',
            vesselCode:'',
            voyageCode:'',
            pol:'',
            polSeqNumber:'',
            pod:'',
            fpod:'' ,
            slotAC:'',
            mlo:'',
            reportDate:''
             
    };
    $scope.voyageId='';
    $scope.portIsoCode='';
    
    
    $scope.reportHeader.vessel=$stateParams.vessel;
    $scope.reportHeader.voyage=$stateParams.voyage;
    $scope.reportHeader.pol=$stateParams.pol;
    $scope.reportHeader.pod=$stateParams.pod;
    $scope.reportHeader.fpod=$stateParams.fpod;
    $scope.reportHeader.slot=$stateParams.slot;
    $scope.reportHeader.customer=$stateParams.customer;
    $scope.reportHeader.reportDate=$stateParams.reportDate;
   
    $scope.cancel = function() {
        $location.path("/operations/loading/slotmessage");
    };
    
    
    
    $scope.getList = function() {
        $scope.recievedData = reportHeaderService.messageList($scope.limitCount,$scope.offsetCount);
        $scope.recievedData.then(function(data){
            if(!utilsService.isUndefinedOrNull(data.slotMessageList)){
                $scope.slotMessageList = $scope.slotMessageList.concat(data.slotMessageList);
                $scope.serviceList = data.serviceList;
                $scope.customerList =  data.mloList; 
                $scope.slotList = data.mloList; 
                $scope.messageHeaderList = data.reportList; 
                console.log($scope.messageHeaderList);
            }else{
                logger.log("No Records Found!")
            }
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

  
    
    


  $scope.view = function(){
      
      $scope.reportHeader.reportDate = $('#reportDate').val();
      
      if($scope.reportHeader.vessel==null || $scope.reportHeader.vessel==undefined || $scope.reportHeader.vessel==""){
          logger.logError('Please Select Vessel!');
      }else if($scope.reportHeader.voyage==null || $scope.reportHeader.voyage==undefined || $scope.reportHeader.voyage==''){
          logger.logError('Please Select Voyage!');
      }
      else{
          if($scope.reportHeader.pol!=null && ($scope.reportHeader.pol).indexOf("-")!=-1){
              var code = ($scope.reportHeader.pol).split('-');
              $scope.selectedSlotList.pol        =  code[0] ;
              $scope.selectedSlotList.polSeqNumber = code[1];
          }
          $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
          $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
          $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
          $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
          $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
          $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
          $scope.selectedSlotList.reportDate     =  $scope.reportHeader.reportDate;

          
          
  debugger;
         
          var url = 'app/slotMessage/viewNotMappedSlotMessage';
          $http.post(url,$scope.selectedSlotList).success(function(data) {
              
              $scope.slotMessageList = data.slotMessageList;
              console.log("slot msg list customer update");
              console.log($scope.slotMessageList );
              $scope.rowCollection = $scope.slotMessageList;
              console.log($scope.rowCollection );
          }).error(function(data) {
                  
          });            
        
          $scope.itemsByPage = 150;
      }
    };
    $scope.view();
  
    $scope.updateCustomerSlotMap = function(slotMsgList){
    
        console.log("update customer slot list");
        console.log(slotMsgList);
           $http.post('app/slotMessage/updateCustomerSlot',slotMsgList).success(function(result) {
                if (result.success) {
                    logger.logSuccess(result.message);
                    $state.reload();
                }else{
                    logger.logError(result.message);
                } 
            }).error(function(result) {
                console.log("data" + result);
            });
    };
    
  
   
   $scope.reset = function(){
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       $scope.reportHeader.pol = '';
       $scope.reportHeader.pot = '';
       $scope.reportHeader.voyage = '';
       $scope.reportHeader.pod = '';
       $scope.reportHeader.customer = '';
       $scope.reportHeader.vessel = '';
       $scope.reportHeader.fpod = '';
       $scope.reportHeader.slot = '';
       $scope.slotMessageList = [];
   };
   
   $scope.exportSMExcel = function(){
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       var code = ($scope.reportHeader.pol).split('-');
       $scope.selectedSlotList.pol        =  code[0] ;
       $scope.selectedSlotList.polSeqNumber = code[1];
       $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
       $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
       $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
       $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
       $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
       $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
       $scope.selectedSlotList.reportDate  =  $scope.reportHeader.reportDate;


       if($scope.reportHeader.vessel==''){
           logger.logError('Please Select Vessel!');
       }else if($scope.reportHeader.voyage==''){
           logger.logError('Please Select Voyage!');
       }
       else{
           $http.post('app/slotMessage/excelExport', $scope.selectedSlotList).success(function(data) {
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
       
       $scope.reportHeader.reportDate = $('#reportDate').val();
       
       var code = ($scope.reportHeader.pol).split('-');
       $scope.selectedSlotList.pol        =  code[0] ;
       $scope.selectedSlotList.polSeqNumber = code[1];
       $scope.selectedSlotList.pod        =  $scope.reportHeader.pod;
       $scope.selectedSlotList.mlo        =  $scope.reportHeader.customer;
       $scope.selectedSlotList.vesselCode =  $scope.reportHeader.vessel;
       $scope.selectedSlotList.fpod       =  $scope.reportHeader.fpod;
       $scope.selectedSlotList.voyageCode =  $scope.reportHeader.voyage;
       $scope.selectedSlotList.slotAC     =  $scope.reportHeader.slot;
       $scope.selectedSlotList.reportDate     =  $scope.reportHeader.reportDate;


       $scope.slotMessageList =    reportHeaderService.viewSlotMessage($scope.selectedSlotList);  
       $scope.slotMessageList.then(function(data){
           $scope.slotMessageList = data.slotMessageList;
           angular.copy($scope.messageHeaderList,$scope.columnHeader);
       });
       
       $scope.itemsByPage = 10000;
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
