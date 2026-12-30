'use strict';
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
      this.viewSlotMessage = function(selectedSlotList){};
      this.exportSlotMessage = function(selectedSlotList){};
  });
  
  
app.controller('dangerousGoodsUploadCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$timeout,reportHeaderService) {

    $scope.pageCounters = [ 10, 15, 20, 25, 50, 75, 100, 150, 500, 1000 ,10000];
    $scope.itemsByPage = '';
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
    $scope.rowCollection = [];
    $scope.isCollapsed = false;
    
    $scope.slotMsgChkAll = false;
    $scope.slotMsgCheck = false;
    $scope.header={
           vessel:'',
           voyage:''
    };
     
    $scope.contDtlList=[];
    
    $scope.search = function(){
          $scope.rowCollection = [];
             $http.get('app/dangerousGoods/getdetails?voyage='+$scope.header.voyage).success(function(data) {
                console.log(data);
                for(var i=0;i<data.dangerousGoodsFileUploadBeanList.length;i++){
	
                    data.dangerousGoodsFileUploadBeanList[i].select=true;
                }
                $scope.rowCollection=data.dangerousGoodsFileUploadBeanList;
            })
     }
     $scope.search();
     
     
      
    
    
    var url = 'app/slotMessage/agentOruser';
    $http.get(url).success(function(data) {
        $scope.agent=data;
    });
    
             
    
    