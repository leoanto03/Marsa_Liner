<div class="modal-header">
 <!-- <button type="button" class="close" ng-click="$hide()">&times;</button> -->
 <h3 class="modal-title">Audit Trial Log</h3>
</div>
<div class="modal-body">
 <div class="table-responsive ">
  <table class="table table-striped table-hover dataTable no-footer">
   <thead class="dataTables-Main-Head">
    <tr>
     <th data-ng-repeat="headerName in lHeaderName">{{headerName}}</th>
     <th>Modified By</th>
     <th>Modified Date</th>
    </tr>
   </thead>
   <tbody class="dataTables-Main-Body">
    <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="dataObj in lDataObj">
     <td data-ng-repeat="headerValue in lHeaderValue"
      data-ng-class="{'highlight-modified':lDataObj[$parent.$index].object[headerValue] != lDataObj[$parent.$index-1].object[headerValue]&&$parent.$index>0}">
      {{dataObj.object[headerValue]}}</td>
     <td>{{dataObj.who}}</td>
     <td>{{dataObj.when}}</td>
    </tr>
   </tbody>
  </table>
 </div>
</div>
<!-- <div class="modal-footer">
 <button class="btn btn-primary" type="button" ng-click="ok()">OK</button>
 <button class="btn btn-warning" type="button" ng-click="cancel()">Cancel</button>
</div> -->