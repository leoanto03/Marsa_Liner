
'use strict';

app.controller('transshiftbookCtrl', function($scope,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {
$scope.fromvesselList=[];
$scope.fromvoyageList=[];
$scope.fromPortList=[];
$scope.tovesselList=[];
$scope.tovoyageList=[];
$scope.toPortList=[];

$scope.book={
        fromvessel:'',
        fromvoyage:'',
        fromPol:'',
        fromPod:'',
        fromFpod:'',
        tovessel:'',
        tovoyage:'',
        toPol:'',
        toPod:'',
        toFpod:''
}
$scope.$watch('book.fromvessel', function(newValue, oldValue) {
    if (newValue != '' && newValue != undefined) {
        $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
            $scope.fromvoyageList = datas;

        }).error(function(data) {

        });
    } else {
        $scope.book.fromvoyage = '';
        $scope.fromvoyageList = [];
        $scope.book.fromPol = '';
        $scope.book.fromPod = '';
        $scope.book.fromFpod = '';
        $scope.fromPortList = [];
    }
});

$scope.$watch('book.tovessel', function(newValue, oldValue) {
    if (newValue != '' && newValue != undefined) {
        $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
            $scope.fromvoyageList = datas;

        }).error(function(data) {

        });
    } else {
        $scope.book.tovoyage = '';
        $scope.fromvoyageList = [];
        $scope.book.toPol = '';
        $scope.book.toPod = '';
        $scope.book.toFpod = '';
        $scope.toPortList = [];
    }
});

$scope.$watch('portmsg.voyage', function(newValue, oldValue) {
    if (newValue != '' && newValue != undefined) {
        $http.post('app/portmsg/voyageport', newValue).success(function(datas) {
            $scope.portList = datas.commonUtilityBean;

        }).error(function(data) {

        });
    } else {
        $scope.portmsg.pol = '';
        $scope.portmsg.pod = '';
        $scope.portList = [];
    }
});


$scope.dropdown = function() {
      
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

      
    }
    $scope.dropdown();
});