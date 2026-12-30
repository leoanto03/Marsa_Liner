<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection2" st-safe-src="rowCollection2">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
          <thead>
           <tr role="row">
               <th class="sorting width_30" st-sort="empId">Employee Id</th>
       <th class="sorting width_30" st-sort="sectorCode">Sector</th>
       <th class="sorting width_30" st-sort="portCode">Port</th>
      <th class="width_5">Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection2">
            <td>{{objTranslationItem.empId}}</td>
            <td>{{objTranslationItem.sectorCode}}</td>
            <td>{{objTranslationItem.portCode}}</td>
            <td class="td-actions">
             <span class="delete-button" data-ng-click="deleteRow(objTranslationItem,$index)" tooltip="Delete Row">
              <i class="fa fa-trash-o"></i>
             </span>
            </td>
           </tr>
          </tbody>
         </table>
        </div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-danger" ng-click="cancel()" type="button">
            <i class="fa fa-close"></i>
            Cancel
           </button>
          </div>
         </div>
        </div>
         <footer class="panel-footer">
         <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
        </footer>
      </div>
     </div>
     </div>
     
  

