'use strict';
app.controller('inventoryCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.viewInventory=false;

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};
    
    $scope.inventory={
            fromDate:'',
            toDate:'',
            vesselCode:''
         }
    $('#inventory_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $('#inventory_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $http.get('app/invoice/getVessel').success(function(vslList) {
        $scope.vesselList = vslList.vesselname;
       });
    
    
    
 
    
    
    $scope.InventryList = function() {
        var url = 'app/inventory/list?=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lInventryResultBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

//    $scope.InventryList();
    
    $scope.viewInventry = function(){
        var vesselCode= $scope.inventory.vesselCode;
        var frmDate=$scope.inventory.fromDate;
     //   alert(vesselCode + " "+frmDate);
        console.log($scope.inventory.fromDate);
        debugger
       if($scope.inventory.vesselCode !=undefined &&  $scope.inventory.vesselCode !=""){
            $scope.viewInventory=true;
            $scope.populateInventryGrid();
      }else{
            logger.logError("Please select required fields");
        }
       
       /* $scope.pl.fromDate = $('#fromDate').val();
        $scope.pl.toDate = $('#toDate').val();
        $http.post('app/inventory/list',$scope.pl).success(function(datas) {
            debugger;
            $scope.populateInventryGrid(datas);
            console.log(datas);
            }).error(function(datas) {
        });*/
    }
    
    
    $scope.populateInventryGrid = function(){
        debugger;
        $("#inReportGrid").jqGrid({
            //data: cListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowList: [10,20,30],
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Vessel Name','Last Supplied Date','ROB Fuel Oil(MT)','ROB Gas Oil(MT)','Fuel Oil Last Rate','Gas Oil Last Rate'],
            colModel:[
                      {name:'VESSEL',index:'VESSEL', width:210, align:"left",searchoptions:{sopt:['cn']}},
                      {name:'FO_LAST_SUPPLIED_DT',index:'FO_LAST_SUPPLIED_DT', width:210, searchoptions:{sopt:['cn']},hidden:false},
                      {name:'FO_OPENING_STOCK',index:'FO_OPENING_STOCK', width:210, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                      {name:'GO_OPENING_STOCK',index:'GO_OPENING_STOCK', width:210, searchoptions:{sopt:['cn']},hidden:false},
                      {name:'FO_RATE',index:'FO_RATE', width:210, searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                      {name:'GO_RATE',index:'GO_RATE', width:210, searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}

                      ],
            pager: "#inReportGridPage",
            viewrecords: true,
            //caption: 'Profit And Loss List',
            ignoreCase: true,
           // subGrid: true,
           /* subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
                "openicon" : 'fa fa-plus-circle',
                "reloadOnExpand" : true
            },*/
            

            footerrow: true,

           
        });
        
    }
    
    $scope.reset=function(){
        $scope.viewInventory=false;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
});
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
  
    
  

