'use strict';
app.controller('fileOverrideCtrl', function($scope, $timeout, $http, logger, $log) {

    var MAX_UPLOAD_SIZE = 12000000; // 12 MB - keep in sync with file.override.maxSize in fileUpload.properties
    var ALLOWED_EXTENSIONS = [ 'js', 'jsp', 'css' ];

    // filled from the server (the app's detected deploy folder) as soon as /basepath answers
    $scope.basePath = '(detecting from server...)';
    $scope.selectedFiles = [];
    $scope.isUploading = false;
    $scope.results = [];
    $scope.fileOverrideLogList = [];

    $scope.formatFileSize = function(bytes) {
        if (!bytes && bytes !== 0) {
            return '';
        }
        if (bytes < 1024) {
            return bytes + ' B';
        }
        if (bytes < 1048576) {
            return (bytes / 1024).toFixed(1) + ' KB';
        }
        return (bytes / 1048576).toFixed(2) + ' MB';
    };

    var getExtension = function(name) {
        var dot = name.lastIndexOf('.');
        return dot === -1 ? '' : name.substring(dot + 1).toLowerCase();
    };

    $scope.getBasePath = function() {
        $http.get('app/fileoverride/basepath').success(function(response) {
            if (response && response.basePath) {
                $scope.basePath = response.basePath;
            }
        });
    };

    $scope.getFileOverrideLogList = function() {
        $http.get('app/fileoverride/list').success(function(response) {
            $scope.fileOverrideLogList = (response && response.fileOverrideLogList) ? response.fileOverrideLogList : [];
        });
    };

    $scope.selectFiles = function(element) {
        $timeout(function() {
            $scope.selectedFiles = element.files ? Array.prototype.slice.call(element.files) : [];
            $scope.results = [];
        });
    };

    $scope.uploadFiles = function() {
        if (!$scope.selectedFiles || $scope.selectedFiles.length === 0) {
            logger.logError('Please choose a .js, .jsp or .css file.');
            return;
        }

        var i;
        for (i = 0; i < $scope.selectedFiles.length; i++) {
            var file = $scope.selectedFiles[i];
            if (ALLOWED_EXTENSIONS.indexOf(getExtension(file.name)) === -1) {
                logger.logError(file.name + ' is not a .js, .jsp or .css file.');
                return;
            }
            if (file.size > MAX_UPLOAD_SIZE) {
                logger.logError(file.name + ' is larger than the ' + $scope.formatFileSize(MAX_UPLOAD_SIZE)
                        + ' limit allowed for this screen.');
                return;
            }
        }

        var formData = new FormData();
        for (i = 0; i < $scope.selectedFiles.length; i++) {
            formData.append('files', $scope.selectedFiles[i]);
        }

        $scope.isUploading = true;
        $scope.results = [];

        $http.post('app/fileoverride/upload', formData, {
            // let the browser set the multipart boundary itself
            transformRequest : angular.identity,
            headers : {
                'Content-Type' : undefined,
                'Accept' : 'application/json'
            }
        }).success(function(response) {
            $scope.isUploading = false;
            if (!response) {
                logger.logError('Upload failed. Please try again.');
                return;
            }

            $scope.results = response.results || [];

            if (response.success) {
                logger.logSuccess(response.message);
            } else {
                logger.logError(response.message || 'Some files could not be replaced. See the details below.');
            }

            // a shrunk file is only ever a warning - the push already went through
            angular.forEach($scope.results, function(item) {
                if (item.warning) {
                    logger.logWarning(item.warning);
                }
            });

            $scope.clearFiles();
            $scope.getFileOverrideLogList();
        }).error(function(data, status) {
            $scope.isUploading = false;
            logger.logError(status === 403 ? 'You do not have rights to override files.'
                    : 'Upload failed - the connection to the server was lost.');
            $log.error('File override upload failed', data);
        });
    };

    $scope.clearFiles = function() {
        $scope.selectedFiles = [];
        angular.element('#overrideFiles').val('');
    };

    $scope.resetForm = function() {
        $scope.results = [];
        $scope.clearFiles();
    };

    $scope.getBasePath();
    $scope.getFileOverrideLogList();

});
