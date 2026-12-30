<%-- <%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="text-right m-t-sm m-r-md">
                <button class="btn btn-primary" type="button" ng-click="exportExcel()">
                    <i class="fa fa-file-excel-o"></i> Export Excel
                </button>
                <a id="kpiExport" style="display:none" href="filePath/KPICategories.xlsx" download="KPICategories.xlsx"></a>
            </div>

            <div class="table-responsive m-t-md">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="catcode">KPI Code</th>
                            <th class="sorting width_15" st-sort="catname">KPI Name</th>
                            <th class="sorting width_10" st-sort="catshortname">Short Name</th>
                            <th class="sorting width_20" st-sort="description">Description</th>
                            <th class="sorting width_10" st-sort="createdby">Created By</th>
                            <th class="sorting width_10" st-sort="createddate">Created Date</th>
                            <th class="sorting width_10" st-sort="status">Status</th>
                            <th class="text-center width_15">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="objItem in displayedCollection" ng-class="$index % 2 == 0? 'even' : 'odd'">
                            <!-- KPI Code with View Link -->
                            <td class="font-blue" style="cursor:pointer" ng-click="view(objItem.catcode)">
                                <span tooltip="{{objItem.catcode}}">{{objItem.catcode}}</span>
                            </td>
                            
                            <td title="{{objItem.catname}}">{{objItem.catname}}</td>
                            <td title="{{objItem.catshortname}}">{{objItem.catshortname}}</td>
                            <td title="{{objItem.description}}">{{objItem.description}}</td>
                            
                         
                            <td title="{{objItem.createdby}}">{{objItem.createdby}}</td>
                            <td title="{{objItem.createddate}}">{{objItem.createddate}}</td>
                            
                            <td>{{objItem.liststatus}}</td>
                            
                            <td class="td-actions text-center">
                                <!-- Edit Button with Security -->
                                <security:authorize access="hasRole('${form_code}_${modify}')">
                                    <span class="edit-button padding-right-5" ng-click="editRow(objItem.catcode)" tooltip="Edit Row">
                                        <i class="fa fa-pencil text-success" style="cursor:pointer"></i>
                                    </span>
                                </security:authorize>

                                <!-- Delete Button with Security -->
                                <security:authorize access="hasRole('${form_code}_${delete}')">
                                    <span class="delete-button" ng-click="deleteRow(objItem.catcode)" tooltip="Delete Row">
                                        <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px; cursor:pointer"></i>
                                    </span>
                                </security:authorize>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div> --%>


<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="text-right m-t-sm m-r-md">
                <button class="btn btn-primary" type="button" ng-click="exportExcel()">
                    <i class="fa fa-file-excel-o"></i> Export Excel
                </button>
                <!-- Hidden anchor for downloading the file -->
                <a id="kpiExport" style="display:none" href="filePath/KPICategories.xlsx" download="KPICategories.xlsx"></a>
            </div>

            <div class="table-responsive m-t-md">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_15" st-sort="catcode">KPI Code</th>
                            <th class="sorting width_20" st-sort="catname">KPI Name</th>
                            <th class="sorting width_10" st-sort="catshortname">Short Name</th>
                            <th class="sorting width_20" st-sort="description">Description</th>
                            <th class="sorting width_10" st-sort="status">Status</th>
                            <th class="text-center width_15">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="objItem in displayedCollection">
                            <!-- Clickable Code for View -->
                            <td class="font-blue" style="cursor:pointer" ng-click="view(objItem.catcode)">
                                {{objItem.catcode}}
                            </td>
                            <td>{{objItem.catname}}</td>
                            <td>{{objItem.catshortname}}</td>
                            <td>{{objItem.description}}</td>
                            <td>
							    <span ng-if="objItem.liststatus === 'Active'" class="label label-success">Active</span>
							    <span ng-if="objItem.liststatus === 'InActive'" class="label label-danger">Inactive</span>
							</td>
                            <td class="td-actions text-center">
                                <security:authorize access="hasRole('${form_code}_${modify}')">
                                    <i class="fa fa-pencil text-success" style="cursor:pointer" title="Edit" ng-click="editRow(objItem.catcode)"></i>
                                </security:authorize>

                                <security:authorize access="hasRole('${form_code}_${delete}')">
                                    <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px; cursor:pointer" title="Delete" ng-click="deleteRow(objItem.catcode)"></i>
                                </security:authorize>
                            </td>
                        </tr>
                        <tr ng-if="displayedCollection.length == 0">
                            <td colspan="6" class="text-center">No Records Found</td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>